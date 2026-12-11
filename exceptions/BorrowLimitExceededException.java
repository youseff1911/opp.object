//يظهر لما العضو يحاول يستعير عدد عناصر اكبر من الحد المسموح له
package exceptions;
public class BorrowLimitExceededException extends Exception
{

    BorrowLimitExceededException(String message)
    {
        super(message);
    }

    
}