public static String solve(int N, int X, int[] A) {
        int j = 0;
        for(int i = 0; i <= N - 1; i++)
        {
            if (A[i] == X)
            {
                return "Yes";
            }
        }
        return "No";
}
