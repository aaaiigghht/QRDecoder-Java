public class CodeWars {

    public static String scanner(int[][] qrcode) {
        StringBuilder bits = new StringBuilder();
        boolean up = true;

        for (int col = 20; col >= 14; col -= 2) {
            for (int i = 0; i < 12; i++) {

                int row = up ? 20 - i : 9 + i;

                for (int x = col; x >= col - 1; x--) {

                    if (bits.length() == 76) {
                        break;
                    }

                    int bit = qrcode[row][x];
                    if ((row + x) % 2 == 0) {
                        bit = 1 - bit;
                    }
                    bits.append(bit);
                }
            }

            up = !up;
        }

        int length = Integer.parseInt(
            bits.substring(4, 12), 2);

        StringBuilder text = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int start = 12 + i * 8;
            text.append((char) Integer.parseInt(
                bits.substring(start, start + 8), 2));
        }
        return text.toString();
    }
}
