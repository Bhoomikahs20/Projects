public final class Modifiers {
  static interface Address1 {
  }

  interface Address2 {  // violation, 'Implied modifier 'static' should be explicit'
  }

  static enum Age1 {
    CHILD, ADULT
  }

  enum Age2 {  // violation, 'Implied modifier 'static' should be explicit'
    CHILD, ADULT
  }

  public static record GoodRecord() {}
  // violation below, 'Implied modifier 'static' should be explicit'
  public record BadRecord() {}

  public static record OuterRecord() {
    static record InnerRecord1(){}
    // violation below, 'Implied modifier 'static' should be explicit'
    record InnerRecord2(){}
  }

   public static final int MAX_VALUE = 100;

  // violation below "'private' modifier out of order with the JLS suggestions"
  final private String example = "Example";

  //violation below, 'annotation modifier does not precede non-annotation modifiers'
  public @Deprecated class Example {}
}
public interface AddressFactory {
  // check enforces code contains "public static final"
  public static final String UNKNOWN = "Unknown";

  String OTHER = "Other";  // violation

  // check enforces code contains "public" or "private"
  public static AddressFactory instance();

  // check enforces code contains "public abstract"
  public abstract Address createAddress(String addressLine, String city);

  List<Address> findAddresses(String city);  // violation

  // check enforces default methods are explicitly declared "public"
  public default Address createAddress(String city) {
    return createAddress(UNKNOWN, city);
  }

  default Address createOtherAddress() {  // violation
    return createAddress(OTHER, OTHER);
  }
}