
class Solution {
    public int strongPasswordChecker(String password) {

        int n = password.length();

        boolean lower = false;
        boolean upper = false;
        boolean digit = false;

        for (char c : password.toCharArray()) {

            if (Character.isLowerCase(c)) {
                lower = true;
            }

            if (Character.isUpperCase(c)) {
                upper = true;
            }

            if (Character.isDigit(c)) {
                digit = true;
            }
        }

        int missing = 0;

        if (!lower) missing++;
        if (!upper) missing++;
        if (!digit) missing++;

        int replace = 0;
        int one = 0;
        int two = 0;

        for (int i = 0; i < n;) {

            int j = i;

            while (j < n && password.charAt(j) == password.charAt(i)) {
                j++;
            }

            int len = j - i;

            if (len >= 3) {

                replace += len / 3;

                if (len % 3 == 0) {
                    one++;
                } else if (len % 3 == 1) {
                    two++;
                }
            }

            i = j;
        }

        if (n < 6) {
            return Math.max(6 - n, missing);
        }

        if (n <= 20) {
            return Math.max(missing, replace);
        }

        int delete = n - 20;

        replace -= Math.min(delete, one);

        replace -= Math.min(Math.max(delete - one, 0), two * 2) / 2;

        replace -= Math.max(delete - one - two * 2, 0) / 3;

        return delete + Math.max(missing, replace);
    }
}
