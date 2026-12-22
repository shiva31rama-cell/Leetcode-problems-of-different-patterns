class BruteForce011 {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] answer = new int[temperatures.length];

        for (int day = 0; day < temperatures.length; day++) {
            for (int future = day + 1; future < temperatures.length; future++) {
                if (temperatures[future] > temperatures[day]) {
                    answer[day] = future - day;
                    break;
                }
            }
        }
        return answer;
    }
}
