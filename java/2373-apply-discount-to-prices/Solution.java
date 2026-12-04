
class Solution {
    public String discountPrices(String sentence, int discount) {

        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();

        for (String word : words) {

            if (word.length() > 1 && word.charAt(0) == '$') {

                boolean valid = true;

                for (int i = 1; i < word.length(); i++) {
                    if (!Character.isDigit(word.charAt(i))) {
                        valid = false;
                        break;
                    }
                }

                if (valid) {
                    long price = Long.parseLong(word.substring(1));

                    double newPrice = price * (100 - discount) / 100.0;

                    word = String.format("$%.2f", newPrice);
                }
            }

            if (result.length() > 0) {
                result.append(" ");
            }

            result.append(word);
        }

        return result.toString();
    }
}
