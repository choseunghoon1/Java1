//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    int cost = 1015000;               // Data
    final double PROFIT = 0.30;       // Data
    final double TAX_RATE = 0.10;     // Data

    int price;                        // Information
    int salesTax, purchaseTax;        // Information
    int tax;                          // Information

    price = (int) (cost * (1 + PROFIT));
    salesTax = (int) (price * TAX_RATE);
    purchaseTax = (int) (cost * TAX_RATE);
    tax = salesTax - purchaseTax;

    System.out.printf("**** 납부세액 계산 ****\n");
    System.out.printf("\t매입원가 : %,d 원\n", cost);
    System.out.printf("\t정가 : %,d 원\n", price);
    System.out.printf("\t매출세액 : %,d 원\n", salesTax);
    System.out.printf("\t매입세액 : %,d 원\n", purchaseTax);
    System.out.printf("\n\t납부세액 : %,d 원\n", tax);
}
