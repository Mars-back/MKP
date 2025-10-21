public class CompressionDecorator extends MessageDecorator
{
    public CompressionDecorator(Message message)
    {
        super(message);
    }

    @Override
    public String getContent()
    {
        String baseContent = super.getContent();
        return baseContent.trim().replaceAll("\\s+", " ");
    }
}