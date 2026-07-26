public class loops {
    public static void main(String[] args) {
        loops();
    }

    public static void loops() {

        /*
         * for (int i = 0; i < 10; i++) {
         * System.out.println(i);
         * }
         */
        boolean value = true;
        int i = 0;
        while (value) {
            System.out.println(i);
            if (i == 10)
                value = false;
            i++;
        }
    }

}
