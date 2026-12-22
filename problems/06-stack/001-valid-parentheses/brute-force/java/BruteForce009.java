class BruteForce009 {
    public boolean isValid(String text) {
        String remaining = text;

        while (true) {
            String next = remaining
                .replace("()", "")
                .replace("[]", "")
                .replace("{}", "");

            if (next.equals(remaining)) {
                break;
            }
            remaining = next;
        }

        return remaining.isEmpty();
    }
}
