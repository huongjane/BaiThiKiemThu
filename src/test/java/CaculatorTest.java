import org.example.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class CaculatorTest {
    private Calculator calculator;

    @BeforeAll // only one baby, chạy 1 lần duy nhất trước tất cả các test
    public static void setUpBeforeClass() throws Exception {
        System.out.println("Run once before all tests");
    }

    @BeforeEach // chạy 1 lần trước mỗi test
    public void setUp() throws Exception {
        calculator = new Calculator();
        System.out.println("Run once before each test");

    }

    @Test
    public void testSubtract(){
        assertEquals(-1, calculator.subtract(2,3));
    }

    @Test
    public void testMultiply(){
        assertEquals(6, calculator.multiply(2,3));
    }

    @Test
    public void testDivide(){
        assertEquals(3, calculator.divide(9,3));
    }


    @AfterEach //chay 1 lan sau moi test
    public void tearDown() throws Exception {
        System.out.println("Run after each test");
    }
    @AfterAll //chay mot lan duy nhat sau khi hoan thanh toan bo test
    public static void tearDownAfterClass() throws Exception {
        System.out.println("Run once after each test");
    }
    @Test
    public void testDivideByZero_assertThorws(){
        ArithmeticException exception = assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10, 0)
        );
        assertEquals("Can not divide by zero", exception.getMessage());
    }
    @Test
    public void testDiviceByZero_tryCatch(){
        try {
            //Phát sinh ngoại lệ
            calculator.divide(10, 0);
            //Nếu ko ném ra ngoại lệ thì test thất bại
            fail("Expected ArithmeticException was not thrown!");
        }
        catch (ArithmeticException e) {
            assertEquals("Can not divide by zero", e.getMessage());
        }
    }
    //Phuoưng thức tùy chỉnh
    private static <T extends Throwable> T expectedException(Class<T> type, Runnable code){
        //Tái sử dụng assertThrows trả về exception
        return assertThrows(type, code::run);
    }
    @Test
    public void testDivideByZero_helper(){
        //Gọi helper để phát sinh ngoại lệ
        ArithmeticException exception = expectedException(ArithmeticException.class,
                () -> calculator.divide(10, 0));
        assertTrue(exception.getMessage().contains("Can not divide by zero"));
    }
    @Test
    void testAllOperationWithInternalError(){
        assertAll("Minh họa gom nhiều tets lỗi (ErrorCollertor)",//Test nhiều case cùng lúc
                //Sai vẫn chạy tiếp
                () -> assertEquals(7, calculator.add(4, 5)),
                () -> assertEquals(1, calculator.subtract(3, 4)),
                () -> assertEquals(20, calculator.multiply(4, 5)),
                () -> assertEquals(4, calculator.divide(16, 4)),
                () -> assertThrows(ArithmeticException.class,
                        () -> calculator.divide(10, 0),
                        "Chia cho 0 phari phát sinh ngoại lệ!")
                        );
    }
    //Truyền tham số với @ValueSource
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5})//Kiểu nguyên, thực, chuỗi,...
    @DisplayName("Minh họa @ValueSource, phương thức add(x, 0)")
    void testAdd(int number){
        assertEquals(number + 3, calculator.add(number, 3));
        System.out.println("Tổng: " + calculator.add(number, 3));
    }

    //Sưr dụng @CsvSource = Comma SeparateValue
    @ParameterizedTest
    @CsvSource({
            //Mỗi dòng chứa bộ 3 giá trị bao gồm tham số và kết quả mong muốn
            "1,2,3",
            "5,7,12",
            "-3,3,0",
    })
    void testAdd_withSvcSource(int a, int b, int c){
        assertEquals(c, calculator.add(a, b));
        System.out.println("Kết quả: " + calculator.add(a, b));
    }

    //Sử dụng @CsvFileSource
    @ParameterizedTest
    @CsvFileSource(resources =  "/test-data.csv", numLinesToSkip = 1)
    void testAdd_withCsvFileResource(int a, int b, int c){
        assertEquals(c, calculator.add(a, b));
        System.out.println("Kết quả: " + calculator.add(a, b));
    }
    //Sử dụng @MothodSource
    @ParameterizedTest
    @MethodSource("addArgumentsProvider")
    void testAdd_withMethodSource(int a, int b, int c){
        assertEquals(c, calculator.add(a, b));
    }

    static Stream<Arguments> addArgumentsProvider(){
        return Stream.of(
                Arguments.of(3, 4, 7),
                Arguments.of(100, 200, 300),
                Arguments.of(-1, -2, -3)
        );
    }
    //Sử dụng @EnumSource
    @ParameterizedTest
    @EnumSource(TestOperand.class)
    void testAdd_withEnumSource(TestOperand operand){
        int x = switch (operand){
            case ONE -> 1;
            case TWO -> 2;
            case THREE -> 3;
        };
        int result = calculator.add(x, 3);
        assertEquals(x + 3, result);
    }
    enum TestOperand{
        ONE, TWO, THREE
    }

}
