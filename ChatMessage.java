public class ChatMessage implements Message
{
    private String text;

    public ChatMessage(String text)
    {
        this.text = text;
    }

    @Override
    public String getContent()
    {
        return text;
    }
}