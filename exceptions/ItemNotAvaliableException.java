//معناه ان العنصر غير متاح
package exceptions;

public class ItemNotAvaliableException extends Exception {

    ItemNotAvaliableException(String message)
    {
        super(message);
    }
}