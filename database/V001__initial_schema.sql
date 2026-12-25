-- PROPOSTA: executar apenas em banco de desenvolvimento vazio.
BEGIN;
CREATE TABLE app_user (
 id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
 email text NOT NULL UNIQUE CHECK (email = lower(trim(email)) AND email <> ''),
 password_hash text NOT NULL,
 role text NOT NULL CHECK (role IN ('STUDENT','TEACHER','ADMIN')),
 created_at timestamptz NOT NULL DEFAULT now()
);
CREATE TABLE laboratory (
 id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
 code text NOT NULL UNIQUE, title text NOT NULL
);
CREATE TABLE engine_version (
 id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
 language text NOT NULL CHECK (language IN ('JAVA','PYTHON')),
 version text NOT NULL, UNIQUE(language,version)
);
CREATE TABLE simulation_run (
 id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
 user_id bigint NOT NULL REFERENCES app_user(id),
 laboratory_id bigint NOT NULL REFERENCES laboratory(id),
 engine_version_id bigint NOT NULL REFERENCES engine_version(id),
 input_data jsonb NOT NULL, output_data jsonb,
 status text NOT NULL CHECK (status IN ('RUNNING','SUCCESS','ERROR')),
 error_code text, started_at timestamptz NOT NULL DEFAULT now(),
 finished_at timestamptz, duration_ms bigint CHECK (duration_ms >= 0),
 CHECK (finished_at IS NULL OR finished_at >= started_at),
 CHECK ((status='RUNNING' AND finished_at IS NULL AND duration_ms IS NULL AND output_data IS NULL AND error_code IS NULL) OR
 (status='SUCCESS' AND finished_at IS NOT NULL AND duration_ms IS NOT NULL AND output_data IS NOT NULL AND error_code IS NULL) OR
 (status='ERROR' AND finished_at IS NOT NULL AND duration_ms IS NOT NULL AND error_code IS NOT NULL AND output_data IS NULL))
);
CREATE TABLE run_step (
 run_id bigint REFERENCES simulation_run(id), step_no integer CHECK(step_no BETWEEN 1 AND 1000),
 state jsonb NOT NULL, PRIMARY KEY(run_id,step_no)
);
CREATE TABLE exercise (
 id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
 laboratory_id bigint NOT NULL REFERENCES laboratory(id), statement text NOT NULL, expected_result jsonb NOT NULL
);
CREATE TABLE attempt (
 id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
 user_id bigint NOT NULL REFERENCES app_user(id), exercise_id bigint NOT NULL REFERENCES exercise(id),
 answer jsonb NOT NULL, score numeric(5,2) NOT NULL CHECK(score BETWEEN 0 AND 100),
 created_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX ix_run_user_date ON simulation_run(user_id,started_at DESC);
CREATE INDEX ix_run_lab ON simulation_run(laboratory_id);
CREATE INDEX ix_run_engine ON simulation_run(engine_version_id);
CREATE INDEX ix_exercise_lab ON exercise(laboratory_id);
CREATE INDEX ix_attempt_user ON attempt(user_id,created_at DESC);
CREATE INDEX ix_attempt_exercise ON attempt(exercise_id);
COMMIT;
