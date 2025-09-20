package datastructures;

/**
 * TODOs for the extra credit assignment:
 *  1. Implement the following hash functions so they distribute keys well:
 *     • multiplication(int k, int size)
 *     • folding(int key, int m)
 *     • foldingFour(int k, int size)
 *     • random(int key, int m)
 *     • midsquare(int k, int size)
 *
 *  2. Leave division() and fibonacci() as‑is (already implemented).
 *
 *  Uncomment/replace the UnsupportedOperationException in each method
 *  body once you've written the code.
 */

import java.util.Random;
// helper that records unimplemented calls
import datastructures.NotImplemented;

/** Five simple hash functions that operate on an int key. */
public final class HashFunctions {

    private HashFunctions() { }

    /* --- classic hashes -------------------------------------------------- */
    public static int division(int key, int m) {
        return Math.floorMod(key, m);          // handles negatives
    }

    /* --- */

    public static int multiplication(int k, int size) {      // ⌊m (kA mod 1)⌋
        double A = (Math.sqrt(5) - 1) / 2;
        double frac = (k * A) % 1;
        return (int) Math.floor(size * frac);
    }

    /* —— folding (3-digit groups) —— */
    public static int folding(int key, int m) {
        key = Math.abs(key);
        int sum = 0;
        while (key > 0) {
            sum += key % 1000;
            key /= 1000;
        }
        return sum % m;    }

    public static int foldingFour(int k, int size) {             // fold 4-digit blocks
        k = Math.abs(k);
        int sum = 0;
        while (k > 0) {
            sum += k % 10000;
            k /= 10000;
        }
        return sum % size;    }


    /* —— random (consistent per run) —— */
    private static final Random RAND = new Random(123456789);
    private static final java.util.Map<Integer,Integer> randomMap = new java.util.HashMap<>();
    public static int random(int key, int m) {
        if (!randomMap.containsKey(key)) {
            randomMap.put(key, RAND.nextInt(m));
        }
        return randomMap.get(key);
    }

    public static int midsquare(int k, int size) {           // middle bits of k²
        long square = (long) k * k;
        String s = String.valueOf(square);
        int mid = s.length() / 2;
        int start = Math.max(0, mid - 1);
        int end = Math.min(s.length(), mid + 1);
        int middleDigits = Integer.parseInt(s.substring(start, end));
        return middleDigits % size;
    }

    public static int fibonacci(int k, int size) {           // φ-based hashing
        final double φ = (1 + Math.sqrt(5)) / 2;
        return (int) Math.floor(size *
                ((k * (φ - 1)) % 1));
    }

    /* --- helpers for double hashing ------------------------------------- */

    /** Second-hash must never return 0; we make it odd so it’s coprime to a power-of-two table size. */
    public static int secondHash(int k, int size) {
        return 1 + Math.floorMod(midsquare(k, size - 2), size - 1);
    }

    /* —— custom: mix bits —— */
    public static int custom(int key, int m) {
        int h = key;
        h ^= (h >>> 20) ^ (h >>> 12);
        h ^= (h >>> 7)  ^ (h >>> 4);
        return Math.floorMod(h, m);
    }

    /* ——  double hashing —— */
    public static int some_other_hash_function(int key, int m) {
        int h = key;
        return NotImplemented.intStub("HashFunctions.some_other_hash_function() [optional]");

    }
}