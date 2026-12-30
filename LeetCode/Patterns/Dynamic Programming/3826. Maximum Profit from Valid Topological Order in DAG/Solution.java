class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }
        int N = 1 << n;
        int[] dp = new int[N];
        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < N; mask++) {
            if (dp[mask] < 0) continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) continue;
                if ((pre[i] & mask) != pre[i]) continue;
                int nmask = mask | (1 << i);
                dp[nmask] = Math.max(dp[nmask], dp[mask] + score[i] * pos);
            }
        }
        return dp[N - 1];
    }
}

// ========================================
//        JAVA DSA - HASHING ROADMAP
// ========================================
 
// TOTAL PROBLEMS: 38
// LEVELS: 3
 
// GOAL:
// Master HashSet, HashMap, Frequency Counting,
// Prefix Sum, Sliding Window and Hashing Patterns.
 
// ========================================
// LEVEL 1 - HASHING FUNDAMENTALS
// ========================================
 
// Goal:
// Understand HashSet, HashMap, frequency
// counting and basic key-value operations.
 
// 1. Contains Duplicate - LC 217 [DONE]
// 2. Intersection of Two Arrays - LC 349 [DONE]
// 3. Contains Duplicate using HashMap - LC 217 [DONE]
// 4. Two Sum - LC 1 [DONE]
// 5. Happy Number - LC 202
// 6. Ransom Note - LC 383
// 7. First Unique Character in a String - LC 387
// 8. Valid Anagram - LC 242
// 9. Majority Element - LC 169
// 10. Isomorphic Strings - LC 205
// 11. Word Pattern - LC 290
// 12. Unique Number of Occurrences - LC 1207
 
// ----------------------------------------
// CONCEPTS TO LEARN:
// ----------------------------------------
 
// 1. HashSet creation
// 2. HashSet add()
// 3. HashSet contains()
// 4. HashSet remove()
// 5. HashMap creation
// 6. HashMap put()
// 7. HashMap get()
// 8. HashMap containsKey()
// 9. HashMap getOrDefault()
// 10. Frequency counting
// 11. Character mapping
// 12. Cycle detection
 
// ========================================
// LEVEL 2 - INTERMEDIATE HASHING
// ========================================
 
// Goal:
// Master frequency counting, grouping,
// array hashing and mathematical patterns.
 
// 13. Intersection of Two Arrays II - LC 350
// 14. Find the Difference - LC 389
// 15. Longest Palindrome - LC 409
// 16. Find Common Characters - LC 1002
// 17. Number of Good Pairs - LC 1512
// 18. Check If N and Its Double Exist - LC 1346
// 19. Longest Consecutive Sequence - LC 128
// 20. Sort Characters By Frequency - LC 451
// 21. Top K Frequent Elements - LC 347
// 22. Group Anagrams - LC 49
// 23. Count Number of Bad Pairs - LC 2364
// 24. 4Sum II - LC 454
 
// ----------------------------------------
// CONCEPTS TO LEARN:
// ----------------------------------------
 
// 1. Advanced frequency counting
// 2. HashMap with arrays
// 3. HashSet sequence detection
// 4. HashMap with sorting
// 5. HashMap grouping
// 6. HashMap with mathematical logic
// 7. Pair sum frequency
// 8. Bucket sorting
// 9. HashMap iteration
// 10. HashMap with strings
 
// ========================================
// LEVEL 3 - ADVANCED HASHING
// ========================================
 
// Goal:
// Master Prefix Sum + HashMap and
// Sliding Window + Hashing.
 
// ----------------------------------------
// PART A - PREFIX SUM + HASHMAP
// ----------------------------------------
 
// 25. Subarray Sum Equals K - LC 560
// 26. Find Subarrays With Sum Zero - GFG
// 27. Longest Subarray With Sum K - GFG
// 28. Contiguous Array - LC 525
// 29. Binary Subarrays With Sum - LC 930
// 30. Subarray Sums Divisible by K - LC 974
// 31. Continuous Subarray Sum - LC 523
// 32. Count Subarrays With Given XOR - GFG
 
// ----------------------------------------
// CONCEPTS TO LEARN:
// ----------------------------------------
 
// 1. Prefix Sum
// 2. Prefix Sum + HashMap
// 3. Prefix Sum frequency counting
// 4. Prefix Sum with indices
// 5. Prefix Sum with modulo
// 6. Prefix XOR
// 7. Subarray counting
// 8. Longest subarray problems
 
// ----------------------------------------
// PART B - SLIDING WINDOW + HASHING
// ----------------------------------------
 
// 33. Contains Duplicate II - LC 219
// 34. Longest Substring Without
//     Repeating Characters - LC 3
// 35. Permutation in String - LC 567
// 36. Find All Anagrams in a String - LC 438
// 37. Subarrays With K Different
//     Integers - LC 992
// 38. Minimum Window Substring - LC 76
 
// ----------------------------------------
// CONCEPTS TO LEARN:
// ----------------------------------------
 
// 1. Sliding Window
// 2. Fixed-size Sliding Window
// 3. Variable-size Sliding Window
// 4. Sliding Window + HashSet
// 5. Sliding Window + HashMap
// 6. Character frequency in windows
// 7. Two-pointer technique
// 8. Window expansion and shrinking
 
// ========================================
//           PROGRESS TRACKER
// ========================================
 
// LEVEL 1:
// Total: 12
// Completed: 4
// Remaining: 8
 
// LEVEL 2:
// Total: 12
// Completed: 0
// Remaining: 12
 
// LEVEL 3:
// Total: 14
// Completed: 0
// Remaining: 14
 
// ----------------------------------------
 
// TOTAL PROBLEMS: 38
// COMPLETED: 4
// REMAINING: 34
 
// ========================================
//       HOW TO SOLVE EACH PROBLEM
// ========================================
 
// STEP 1:
// Understand what the problem is asking.
 
// STEP 2:
// Understand the brute-force approach.
 
// STEP 3:
// Understand other possible approaches.
 
// STEP 4:
// Identify the optimal approach.
 
// STEP 5:
// Understand why it is optimal.
 
// STEP 6:
// Perform a manual dry run.
 
// STEP 7:
// Write Java code without looking.
 
// STEP 8:
// Understand each important line.
 
// STEP 9:
// Calculate time and space complexity.
 
// STEP 10:
// Solve the problem again without help.
 
// ========================================
//           FINAL TARGET
// ========================================
 
// After completing all 3 levels,
// you should have strong knowledge of:
 
// 1. HashSet
// 2. HashMap
// 3. Frequency Counting
// 4. Character Mapping
// 5. Anagrams
// 6. Hashing with Arrays
// 7. Hashing with Mathematics
// 8. Prefix Sum + HashMap
// 9. Prefix XOR
// 10. Sliding Window + Hashing
// 11. Subarray Problems
// 12. Advanced Hashing Patterns
 
// ========================================
//          NEXT PROBLEM
// ========================================
 
// 5. Happy Number - LeetCode 202
 
// ========================================

// SLIDING WINDOW ROADMAP (LeetCode + GFG + Interviews)


// FIXED SIZE WINDOW

// ────────────────────────────────────


// 1. Maximum Sum Subarray of Size K

// 2. First Negative Integer in Every Window of Size K

// 3. Count Occurrences of Anagrams

// 4. Sliding Window Maximum (LeetCode 239)

// 5. Find All Anagrams in a String (LeetCode 438)

// 6. Permutation in String (LeetCode 567)


// VARIABLE SIZE WINDOW

// ────────────────────────────────────


// 7. Longest Substring Without Repeating Characters (LeetCode 3)

// 8. Maximum Consecutive Ones III (LeetCode 1004)

// 9. Fruit Into Baskets (LeetCode 904)

// 10. Longest Repeating Character Replacement (LeetCode 424)

// 11. Longest Substring With At Most K Distinct Characters

// 12. Longest Substring With Exactly K Distinct Characters (GFG)

// 13. Minimum Size Subarray Sum (LeetCode 209)

// 14. Minimum Window Substring (LeetCode 76)


// COUNTING WINDOW PROBLEMS

// ────────────────────────────────────


// 15. Binary Subarrays With Sum (LeetCode 930)

// 16. Count Number of Nice Subarrays (LeetCode 1248)

// 17. Subarray Product Less Than K (LeetCode 713)


// ADVANCED WINDOW PROBLEMS

// ────────────────────────────────────


// 18. Sliding Window Median (LeetCode 480)

// 19. Substring With Concatenation of All Words (LeetCode 30)

// 20. Minimum Operations to Reduce X to Zero (LeetCode 1658)


// MUST KNOW TOP 10

// ────────────────────────────────────


// 1. Maximum Sum Subarray of Size K

// 2. First Negative Integer in Every Window

// 3. Sliding Window Maximum

// 4. Longest Substring Without Repeating Characters

// 5. Maximum Consecutive Ones III

// 6. Fruit Into Baskets

// 7. Longest Repeating Character Replacement

// 8. Minimum Size Subarray Sum

// 9. Minimum Window Substring

// 10. Binary Subarrays With Sum


// IF YOU MASTER THESE 10,

// YOU CAN SOLVE MOST SLIDING WINDOW QUESTIONS

// ON LEETCODE AND GFG.