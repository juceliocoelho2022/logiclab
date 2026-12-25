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
    private static int parse(String s) {
        if (!s.matches("[+-]?[0-9]{1,4}")) throw new IllegalArgumentException("Inteiro invalido");
        int n = Integer.parseInt(s);
        if (Math.abs(n) > 999) throw new IllegalArgumentException("Limite: -999 a 999");
        return n;
    }
    private static void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
}
