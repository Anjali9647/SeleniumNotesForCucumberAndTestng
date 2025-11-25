public class revserNumber {
    public static void main(String []args)
    {
        String revserString="";
        String originalString="AnjaliMasal";

        for(int i=originalString.length()-1;i>=0;i--)
        {
            revserString=revserString+originalString.charAt(i);
        }
        System.out.println("originalString"+originalString);
        System.out.println("revser String"+revserString);

    }
}
