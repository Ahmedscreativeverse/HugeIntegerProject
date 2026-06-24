import exception.HugeIntegerLengthOverflowException;

public class HugeInteger {

    private StringBuilder toString = null;
    int[] array = new int[40];

    private HugeInteger(String object) {
        checkLength(object);
    }

    private void setToString(StringBuilder number){
        this.toString = number;
    }

    private StringBuilder getString(){
        return this.toString;
    }

    public static HugeInteger parse(String number) {

        HugeInteger hugeInteger  =  new HugeInteger(number);
        hugeInteger.setToString(new StringBuilder(number));
        return hugeInteger;
    }

    private void checkLength(String number){
        if (number.length() > 40) throw new HugeIntegerLengthOverflowException("length cannot be more than forty digits");
    }

    @Override
    public String toString() {
        return getString().toString();
    }
}
