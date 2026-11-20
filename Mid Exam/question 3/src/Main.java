//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {

    Scanner keyboard = new Scanner(System.in);

    double time;       // Data
    int totalSeconds;  // 계산용
    int day, hour, minute, second; // Information

    System.out.print("시간 입력 : ");
    time = keyboard.nextDouble();

    totalSeconds = (int) Math.round(time * 3600);

    day = totalSeconds / 86400;
    hour = (totalSeconds % 86400) / 3600;
    minute = (totalSeconds % 3600) / 60;
    second = totalSeconds % 60;

    System.out.printf("\n%.2f 시간은 %d 일 %d 시간 %d 분 %d 초 입니다\n",
            time, day, hour, minute, second);
}
