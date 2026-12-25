class Solution {
    public int flipLights(int n, int presses) {
        Set<String> states = new HashSet<>();
        states.add("1".repeat(n));
        for (int round = 0; round < presses; round++) {
            Set<String> next = new HashSet<>();
            for (String s : states) {
                for (int b = 1; b <= 4; b++) {
                    char[] t = s.toCharArray();
                    for (int i = 1; i <= n; i++) {
                        if (hit(b, i)) t[i - 1] = t[i - 1] == '1' ? '0' : '1';
                    }
                    next.add(new String(t));
                }
            }
            states = next;
        }
        return states.size();
    }

    private boolean hit(int b, int i) {
        return b == 1 || (b == 2 && i % 2 == 0) || (b == 3 && i % 2 == 1) || (b == 4 && i % 3 == 1);
    }
}