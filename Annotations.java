class Annotations {
   // Single parameterless annotation on the same line (violation because allowSamelineSingleParameterlessAnnotation = false)
    @Override public String toString() {
        return "AnnotationLocationTest";
    }

    // Parameterized annotation on the same line (violation because allowSamelineParameterizedAnnotation = false)
    @SuppressWarnings("unchecked") public void testWarning() {
        System.out.println("Testing parameterized annotation");
    }

    // Multiple annotations on the same line (allowed because allowSamelineMultipleAnnotations = true)
    @Deprecated @SuppressWarnings("deprecation")
    public void testDeprecated() {
        System.out.println("Testing multiple annotations");
    }

    // Correct placement for single parameterless annotation
    @Override
    public int hashCode() {
        return 42;
    }

    // Correct placement for parameterized annotation
    @SuppressWarnings("unused")
    public void testCorrectPlacement() {
        int unusedVariable = 10;
    }

}
@SuppressWarnings("unchecked") // violation 'Annotation style must be 'EXPANDED''
@Deprecated // ok as closingParens property set to never
// violation below 'Annotation style must be 'EXPANDED''
@SomeArrays({"unchecked","unused"})
public class Example2
{

}
@SuppressWarnings(value={"unchecked"}) // ok as elementStyle set to expanded
@Deprecated() // violation 'Annotation cannot have closing parenthesis'
// violation below 'Annotation array values cannot contain trailing comma'
@SomeArrays(value={"unchecked","unused",})
class TestStyle2 {

}
class Example1 {
  @Deprecated
  public static final int MY_CONST = 13; // ok

  /** This javadoc is missing deprecated tag. */
  // violation below '@deprecated Javadoc tag with description.'
  @Deprecated
  public static final int COUNTER = 10;

  /**
   * @deprecated
   * <p></p>
   */
  @Deprecated
    public static final int NUM = 123456; // ok

  /**
   * @deprecated
   *  <p>
   */
  @Deprecated
  public static final int CONST = 12; // ok
}
class Example3 extends ParentClass1 {

  /** {@inheritDoc} */
  @Override
  public void test1() { // OK

  }

  /** {@inheritDoc} */
  public void test2() { // violation, 'include @java.lang.Override'

  }

  /** {@inheritDoc} */
  // violation below '{@inheritDoc} tag is not valid at this location.'
  private void test3() {

  }

  /** {@inheritDoc} */
  // violation below '{@inheritDoc} tag is not valid at this location.'
  public static void test4() {

  }
}

// ok below, since we are only checking for '^unchecked$|^unused$'
@SuppressWarnings("")
class Example4 {
  // ok below as VARIABLE_DEF is not configured in tokens to check
  @SuppressWarnings("")
  final int num1 = 1;
  @SuppressWarnings("all")
  final int num2 = 2;
  @SuppressWarnings("unused")
  final int num3 = 3;

  // ok below as PARAMETER_DEF is not configured in tokens to check
  void foo1(@SuppressWarnings("unused") int param) {}

  // ok below, since we are only checking for '^unchecked$|^unused$'
  @SuppressWarnings("all")
  void foo2(int param) {}

  // violation below, 'The warning 'unused' cannot be suppressed at this location'
  @SuppressWarnings("unused")
  void foo3(int param) {}

  // violation below, 'The warning 'unused' cannot be suppressed at this location'
  @SuppressWarnings(true?"all":"unused")
  void foo4(int param) {}
}

// violation below, 'The warning 'unchecked' cannot be suppressed at this location'
@SuppressWarnings("unchecked")
class Test2 {}