//معناه ان العضو غير موجود
package exceptions;
public class MemberNotFoundException extends Exception
{
    MemberNotFoundException(String message)
    {
        super(message);
    }
    
}