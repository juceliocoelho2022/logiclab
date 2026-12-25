package br.com.logiclab;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class Algorithms {
    private Algorithms() { }
    public static String execute(String mode, String input, String target) {
        String[] parts = input.split(",", -1);
        if (parts.length > 30) throw new IllegalArgumentException("Maximo: 30 elementos");
        int[] a = Arrays.stream(parts).map(String::strip).mapToInt(Algorithms::parse).toArray();
        List<String> steps = new ArrayList<>();
        int comparisons = 0, swaps = 0, found = -1;
        steps.add("Inicio: " + Arrays.toString(a));
        switch (mode) {
            case "bubble" -> {
                for (int i = a.length - 1; i > 0; i--) {
                    boolean changed = false;
                    for (int j = 0; j < i; j++) {
                        comparisons++;
                        if (a[j] > a[j+1]) { swap(a,j,j+1); swaps++; changed = true; }
                        steps.add(Arrays.toString(a));
                    }
                    if (!changed) break;
                }
            }
            case "selection" -> {
                for (int i = 0; i < a.length - 1; i++) {
                    int min = i;
                    for (int j = i+1; j < a.length; j++) { comparisons++; if (a[j] < a[min]) min = j; }
                    if (min != i) { swap(a,i,min); swaps++; }
                    steps.add(Arrays.toString(a));
                }
            }
            case "insertion" -> {
                for (int i = 1; i < a.length; i++) {
                    for (int j = i; j > 0; j--) {
                        comparisons++;
                        if (a[j-1] <= a[j]) break;
                        swap(a,j-1,j); swaps++;
                        steps.add(Arrays.toString(a));
                    }
                }
            }
            case "merge", "quick" -> {
                int[] metrics = new int[2];
                if (mode.equals("merge")) merge(a, 0, a.length, steps, metrics);
                else quick(a, 0, a.length - 1, steps, metrics);
                comparisons = metrics[0]; swaps = metrics[1];
            }
            case "linear" -> {
                int key = parse(target);
                for (int i = 0; i < a.length; i++) { comparisons++; steps.add("Indice: " + i); if (a[i] == key) { found = i; break; } }
            }
            case "binary" -> {
                int key = parse(target);
                for (int i = 1; i < a.length; i++) if (a[i-1] > a[i]) throw new IllegalArgumentException("Vetor deve estar ordenado");
                int lo = 0, hi = a.length-1;
                while (lo <= hi) {
                    int mid = lo + (hi-lo)/2; comparisons++; steps.add("Indice: " + mid);
                    if (a[mid] == key) { found = mid; break; }
                    if (a[mid] < key) lo = mid+1; else hi = mid-1;
                }
            }
            default -> throw new IllegalArgumentException("Modo invalido");
        }
        steps.add("Resultado: " + Arrays.toString(a));
        steps.add("Comparacoes: " + comparisons);
        steps.add("Trocas: " + swaps);
        if (mode.equals("linear") || mode.equals("binary")) steps.add("Encontrado: " + found);
        return String.join("\n", steps);
    }
    private static void merge(int[] a, int lo, int hi, List<String> steps, int[] metrics) {
        if (hi - lo <= 1) return;
        int mid = (lo + hi) / 2;
        merge(a, lo, mid, steps, metrics);
        merge(a, mid, hi, steps, metrics);
        int[] copy = Arrays.copyOfRange(a, lo, hi);
        int i = 0, j = mid - lo;
        for (int k = lo; k < hi; k++) {
            if (i == mid - lo) a[k] = copy[j++];
            else if (j == copy.length) a[k] = copy[i++];
            else { metrics[0]++; a[k] = copy[i] <= copy[j] ? copy[i++] : copy[j++]; }
        }
        steps.add(Arrays.toString(a));
    }
    private static void quick(int[] a, int lo, int hi, List<String> steps, int[] metrics) {
        if (lo >= hi) return;
        int pivot = a[hi], i = lo;
        for (int j = lo; j < hi; j++) {
            metrics[0]++;
            if (a[j] <= pivot) {
                if (i != j) { swap(a, i, j); metrics[1]++; steps.add(Arrays.toString(a)); }
                i++;
            }
        }
        if (i != hi) { swap(a, i, hi); metrics[1]++; steps.add(Arrays.toString(a)); }
        quick(a, lo, i - 1, steps, metrics);
        quick(a, i + 1, hi, steps, metrics);
    }
    private static int parse(String s) {
        if (!s.matches("[+-]?[0-9]{1,4}")) throw new IllegalArgumentException("Inteiro invalido");
        int n = Integer.parseInt(s);
        if (Math.abs(n) > 999) throw new IllegalArgumentException("Limite: -999 a 999");
        return n;
    }
    private static void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
}
