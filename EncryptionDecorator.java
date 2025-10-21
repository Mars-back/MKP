public class EncryptionDecorator extends MessageDecorator
{

    public EncryptionDecorator(Message message)
    {
        super(message);
    }

    private String simpleMultiplyEncrypt(String text)
    {
        StringBuilder result = new StringBuilder();

        for (char character : text.toCharArray())
        {
            int originalCode = (int) character;
            int encryptedCode = originalCode * 3;

            result.append(encryptedCode);
            result.append("-");
        }

        if (result.length() > 0)
        {
            result.setLength(result.length() - 1);
        }
        return "ENCRYPTED[" + result.toString() + "]";
    }

    @Override
    public String getContent()
    {
        String baseContent = super.getContent();
        return simpleMultiplyEncrypt(baseContent);
    }
}