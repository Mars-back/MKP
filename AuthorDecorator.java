public class AuthorDecorator extends MessageDecorator
{

    private static final String AUTHOR_NAME = "Автор: Місюрко Мар'ян";

    public AuthorDecorator(Message message)
    {
        super(message);
    }

    @Override
    public String getContent()
    {
        String baseContent = super.getContent();
        return AUTHOR_NAME + " | " + baseContent;
    }
}
