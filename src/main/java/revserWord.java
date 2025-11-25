public class revserWord {

    public static void main(String[] args) {
        String fullString = "Anjali is very hardwoking girl";
        String output = "";

        String[] split = fullString.split(" ");
        for (String s : split) {
            String revserString = "";
            for (int i = s.length() - 1; i >= 0; i--)
                revserString = revserString + s.charAt(i);

            output = output + revserString+" ";
        }
        System.out.println(output);
        }

    }

