# 2048 콘솔 게임 (Java OOP & TDD 리팩토링)

- 개발 기간 : 2026/03/18~2026/03/20

### 주요 학습 목표

- 객체 지향적 사고 및 개발 연습
- 테스트 케이스 구상 및 테스트 가능한 코드 작성 연습

### 개발 및 리팩토링 프로세스

1. 기능 구현 우선의 초기 개발
2. 객체의 역할 및 책임 정의
3. 초기 코드의 기능을 각 객체에 기능 이관
4. 테스트 코드 작성 및 성공 확인
5. 테스트 케이스의 성공을 유지하며, 추가 개념 도출 및 테스트 코드 보완

### Before: 기능 중심의 초기 코드

<details>
<summary>초기 코드 확인</summary>

```java
public class Game2048 {
    private static Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        int moveCount = 0;
        int[][] board = new int[4][4];
        System.out.println("############# 2048 game start #############");
        int targetNumber = -1;

        Random random = new Random();
        int initialTileCount = 0;
        do {
            int row1 = random.nextInt(4);
            int col1 = random.nextInt(4);
            board[row1][col1] = 2;
            initialTileCount++;
        } while (initialTileCount < 2);

        while (targetNumber < 0) {
            System.out.println("Choose the number to make");
            System.out.println("1. 128");
            System.out.println("2. 256");
            System.out.println("3. 512");
            System.out.println("4. 1024");
            System.out.println("5. 2048");
            String level = SCANNER.nextLine();
            switch (level) {
                case "1" -> targetNumber = 128;
                case "2" -> targetNumber = 256;
                case "3" -> targetNumber = 512;
                case "4" -> targetNumber = 1024;
                case "5" -> targetNumber = 2048;
                case "test" -> targetNumber = 16;
                default -> {
                    System.out.println("잘못입력하셨습니다. 1~4 중 선택해주세요");
                }
            }
        }

        while (true) {
            if (moveCount > 0) {
                System.out.println("Moves : " + moveCount);
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(board[i][j] + " ");
                }
                System.out.println();
            }

            String userInput = SCANNER.nextLine();
            boolean isActionsAccepted = false;
            switch (userInput) {
                case "w":
                    for (int j = 0; j < 4; j++) {
                        int targetEmptyRowIndex = 0;
                        int lastMergedRowIndex = -1;

                        for (int i = 0; i < 4; i++) {
                            if (board[i][j] != 0) {
                                int curNumber = board[i][j];
                                if (targetEmptyRowIndex > 0 && board[targetEmptyRowIndex - 1][j] == curNumber && lastMergedRowIndex != targetEmptyRowIndex - 1) {
                                    board[targetEmptyRowIndex - 1][j] *= 2;
                                    board[i][j] = 0;
                                    lastMergedRowIndex = targetEmptyRowIndex - 1;
                                    isActionsAccepted = true;
                                } else {
                                    if (targetEmptyRowIndex != i) {
                                        board[targetEmptyRowIndex][j] = curNumber;
                                        board[i][j] = 0;
                                        isActionsAccepted = true;
                                    }
                                    targetEmptyRowIndex++;
                                }
                            }
                        }
                    }
                    break;

                case "s":
                    for (int j = 0; j < 4; j++) {
                        int targetEmptyRowIndex = 3;
                        int lastMergedRowIndex = -1;

                        for (int i = 3; i >= 0; i--) {
                            if (board[i][j] != 0) {
                                int curNumber = board[i][j];
                                if (targetEmptyRowIndex < 3 && board[targetEmptyRowIndex + 1][j] == curNumber && lastMergedRowIndex != targetEmptyRowIndex + 1) {
                                    board[targetEmptyRowIndex + 1][j] *= 2;
                                    board[i][j] = 0;
                                    lastMergedRowIndex = targetEmptyRowIndex + 1;
                                    isActionsAccepted = true;
                                } else {
                                    if (targetEmptyRowIndex != i) {
                                        board[targetEmptyRowIndex][j] = curNumber;
                                        board[i][j] = 0;
                                        isActionsAccepted = true;
                                    }
                                    targetEmptyRowIndex--;
                                }
                            }
                        }
                    }
                    break;

                case "a":
                    for (int i = 0; i < 4; i++) {
                        int targetEmptyColIndex = 0;
                        int lastMergedColIndex = -1;

                        for (int j = 0; j < 4; j++) {
                            if (board[i][j] != 0) {
                                int curNumber = board[i][j];
                                if (targetEmptyColIndex > 0 && board[i][targetEmptyColIndex - 1] == curNumber && lastMergedColIndex != targetEmptyColIndex - 1) {
                                    board[i][targetEmptyColIndex - 1] *= 2;
                                    board[i][j] = 0;
                                    lastMergedColIndex = targetEmptyColIndex - 1;
                                    isActionsAccepted = true;
                                } else {
                                    if (targetEmptyColIndex != j) {
                                        board[i][targetEmptyColIndex] = curNumber;
                                        board[i][j] = 0;
                                        isActionsAccepted = true;
                                    }
                                    targetEmptyColIndex++;
                                }
                            }
                        }
                    }
                    break;

                case "d":
                    for (int i = 0; i < 4; i++) {
                        int targetEmptyColIndex = 3;
                        int lastMergedColIndex = -1;

                        for (int j = 3; j >= 0; j--) {
                            if (board[i][j] != 0) {
                                int curNumber = board[i][j];
                                if (targetEmptyColIndex < 3 && board[i][targetEmptyColIndex + 1] == curNumber && lastMergedColIndex != targetEmptyColIndex + 1) {
                                    board[i][targetEmptyColIndex + 1] *= 2;
                                    board[i][j] = 0;
                                    lastMergedColIndex = targetEmptyColIndex + 1;
                                    isActionsAccepted = true;
                                } else {
                                    if (targetEmptyColIndex != j) {
                                        board[i][targetEmptyColIndex] = curNumber;
                                        board[i][j] = 0;
                                        isActionsAccepted = true;
                                    }
                                    targetEmptyColIndex--;
                                }
                            }
                        }
                    }
                    break;
            }

            boolean isPlayable = false;
            boolean isMergable = false;
            int[] dx = {1, 0, -1, 0};
            int[] dy = {0, 1, 0, -1};
            List<int[]> emptyList = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == targetNumber) {
                        System.out.printf("You made %d!, Congratulations for clear this game.", targetNumber);
                        return;
                    }
                    if (board[i][j] == 0) {
                        isPlayable = true;
                        emptyList.add(new int[]{i, j});
                    }
                    if (!isMergable) {
                        for (int k = 0; k < dx.length; k++) {
                            int nx = i + dx[k];
                            int ny = j + dy[k];
                            if (nx >= 0 && nx < 4 && ny >= 0 && ny < 4) {
                                if (board[nx][ny] == board[i][j]) {
                                    isMergable = true;
                                }
                            }
                        }
                    }
                }
            }
            if (!isPlayable && !isMergable) {
                System.out.printf("Failed to make %d. game ended.", targetNumber);
                return;
            }
            if (isActionsAccepted) {
                moveCount++;
                Collections.shuffle(emptyList);
                int[] newNumberPosition = emptyList.getFirst();
                board[newNumberPosition[0]][newNumberPosition[1]] = 2;
            }

        }
    }
}
```

</details>

### After: 객체 지향 설계로의 전환

#### 패키지 구성

```text
game/
├─ board/
│  ├─ component/
│  │  ├─ Line.java
│  │  ├─ Tile.java
│  │  └─ TilePosition.java
│  ├─ strategy/
│  │  ├─ RandomTileNumberGenerator.java
│  │  ├─ RandomTilePositionSelector.java
│  │  ├─ TileNumberGenerator.java
│  │  └─ TilePositionSelector.java
│  ├─ GameBoard.java
│  └─ GameBoardManager.java
├─ config/
│  └─ GameConfig.java
├─ direction/
│  └─ MoveDirection.java
├─ exception/
│  └─ GameException.java
├─ io/
│  ├─ ConsoleInputHandler.java
│  ├─ ConsoleOutputHandler.java
│  ├─ InputHandler.java
│  └─ OutputHandler.java
├─ level/
│  └─ GameLevel.java
├─ state/
│  ├─ GameState.java
│  └─ GameStatus.java
├─ Game2048.java
└─ GameApplication.java
```

### 객체별 책임 및 역할

- `GameApplication`
    - 게임을 시작하는 진입점
    - `GameConfig`를 생성하여 게임에 필요한 의존성을 주입하고 `Game2048` 인스턴스를 생성하여 실행
- `Game2048`
    - 게임의 메인 루프를 관리
    - `InputHandler`로부터 사용자 입력을 받고, `GameBoardManager`를 통해 게임 로직을 처리하며, `OutputHandler`를 통해 게임 상태를 출력
- `GameConfig`
    - 게임 실행에 필요한 객체들(`InputHandler`, `OutputHandler`, `TilePositionSelector`, `TileNumberGenerator`)을 `GameBoardManager`
      에 전달
- `InputHandler` / `ConsoleInputHandler`
    - 사용자의 입력을 `GameLevel`과 `MoveDirection`로 변환하여 전달
- `OutputHandler` / `ConsoleOutputHandler`
    - 게임의 상태를 화면에 출력하는 역할
    - 게임 상태, 메시지 등을 콘솔에 출력
- `GameBoardManager`
    - 게임 보드의 전체적인 로직을 관리
    - 게임 보드 초기화, 타일 이동 및 병합, 새로운 타일 생성, 게임보드의 상태 확인 등을 담당
- `GameBoard`
    - 2차원 배열 형태의 게임 보드를 관리
    - 타일의 위치, 빈 공간 확인, 특정 라인 추출 및 삽입 등 보드의 상태와 관련된 기능 제공
- `Line`
    - 게임 보드의 한 줄(행 또는 열)을 나타냄
    - 타일 이동 및 병합 기능 담당
- `Tile`
    - 게임 보드를 구성하는 개별 타일
    - 숫자 값을 가지며, 병합, 값 비교 등의 기능 제공
- `TilePosition`
    - 타일의 2차원 좌표(행, 열)를 나타냄
- `TilePositionSelector` / `RandomTilePositionSelector`
    - 새로운 타일이 생성될 위치를 결정하는 전략
- `TileNumberGenerator` / `RandomTileNumberGenerator`
    - 새로 생성될 타일의 숫자(2 또는 4)를 결정하는 전략
- `GameStatus`
    - 현재 게임의 상태(`IN_PROGRESS`, `COMPLETED`, `FAILED`)와 이동 횟수를 관리
    - 게임 종료 여부 확인 및 상태 변경
- `GameState`
    - 게임의 상태를 나타내는 열거형
- `GameLevel`
    - 게임의 난이도(보드 크기, 목표 점수)를 정의하는 열거형
- `MoveDirection`
    - 사용자의 입력에 따른 타일의 이동 방향(UP, DOWN, LEFT, RIGHT)을 정의
    - 방향에 따른 좌표 계산 로직을 포함
- `GameException`
    - 게임 내에서 발생하는 예외를 처리하기 위한 사용자 정의 예외

### 주요 변경점

1. 2차원 배열 조작 복잡성 해소
    - '타일 이동 및 병합(Line)'과 '2차원 좌표 관리(GameBoard)'로 책임 분리
    - 특정 방향의 타일들을 1차원 Line 객체로 추출하고, 핵심 병합 로직을 Line 내부로 캡슐화 단위 테스트 작성 용이성 확보
2. 이동 방향에 따라 인덱스 계산식이 달라서 발생한 거대한 switch-case문을 Enum 다형성을 활용하여 제거
    - MoveDirection Enum에 toBoardPosition() 추상 메서드를 선언하여, <br>
      각 상수(UP, DOWN, LEFT, RIGHT)가 스스로 1차원 인덱스를 2차원 좌표로 변환하도록 책임을 위임해 가독성 및 확장성 향상
3. 제어 불가 값(난수) 추상화를 통한 테스트 용이성 확보
    - 의존성 주입(DI)을 활용하여 타일 숫자(TileNumberGenerator) 및 위치 선정(TilePositionSelector) 책임을 인터페이스로 추상화
    - 테스트 환경에서는 고정값을 반환하는 테스트용 객체를 주입하도록 설계하여 테스트의 일관성 확보

### 테스트 케이스

<details>
<summary>전체 테스트 케이스 목록</summary>

- `Line`
    - [v] merge: 연속된 두 개의 같은 타일은 하나로 병합된다.
    - [v] merge: 빈 타일이 섞여 있어도 같은 값이면 무시하고 당겨서 병합된다.
    - [v] merge: 세 개의 같은 타일이 있으면 인덱스가 낮은 쪽(앞쪽)의 두 개만 먼저 병합된다.
    - [v] merge: 네 개의 같은 타일이 있으면 두 쌍으로 각각 병합된다.
    - [v] merge: 한 번의 이동에서 이미 병합된 타일은 연쇄적으로 다시 병합되지 않는다.
    - [v] merge: 병합할 타일이 없으면 빈 공간없이 붙인다.
    - [v] merge: Line에 빈 타일이 없고, 모두 다른 값을 가지면 아무 변화도 일어나지 않는다.

- `TilePosition`
    - [v] of: TilePosition의 좌표에 0 미만의 값이 들어갈 경우 IllegalArgumentException을 던진다.
- `Tile`
    - [v] hasSameValueWith: 두 Tile이 0이 아닌 동일한 value를 가진 경우 동일한 value를 가진것으로 취급한다.
    - [v] hasSameValueWith: 두 Tile이 모두 0을 가진 경우 같은 value를 가지지 않은 것으로 취급한다.
    - [v] merge: 동일한 value를 가진 두 객체 병합 시, 두 value값을 합친 새로운 객체를 반환한다.
    - [v] merge: 서로 다른 value를 가진 두 객체 병합 시, IllegalArgumentException을 던진다.

- `GameBoardManager`
    - [v] initializeGame: GameLevel에 지정된 크기만큼 배열이 생성된다.
    - [v] initializeGame: 생성된 board 배열에 초기값 2가 2개 저장된다.
    - [v] applyOnGameBoard: LEFT 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.
    - [v] applyOnGameBoard: RIGHT 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.
    - [v] applyOnGameBoard: UP 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.
    - [v] applyOnGameBoard: DOWN 방향으로 이동 시 타일이 병합되고, movedThisTime이 true가 되며, 새 타일이 생성된다.
    - [v] applyOnGameBoard: 지정된 방향으로 이동 후, 보드에 변화가 없다면 신규 타일은 생성되지 않는다.
    - [v] applyOnGameBoard: 타일 이동 시, 동일한 value가 연속된 경우엔 진행방향의 안쪽부터 병합되며, 타일당 한번만 수행된다.
    - [v] isTargetNumberMade: 목표 숫자가 존재하면 true를 반환한다.
    - [v] isTargetNumberMade: 목표 숫자가 존재하지 않으면 false를 반환한다.

- `GameBoard`
    - [v] GameBoard: TileGrid 초기화 시, value가 0인 Tile로 이뤄진 이차원 배열이 생성된다.
    - [v] isInvalid: 주어진 TilePosition이 TileGrid 안의 유효하지 않은 좌표인지 확인한다.
    - [v] extractEmptyTilePositions: TileGrid 안에 비어있는 타일의 위치를 반환한다.
    - [v] extractLine: 지정된 행의 왼쪽에서부터 오른쪽으로 Line을 추출한다.
    - [v] extractLine: 지정된 행의 오른쪽에서부터 왼쪽 방향으로 Line을 추출한다.
    - [v] extractLine: 지정된 열의 위에서부터 아래 방향으로 Line을 추출한다.
    - [v] extractLine: 지정된 열의 아래에서부터 위 방향으로 Line을 추출한다.
    - [v] insertLine: 지정된 행에 Line의 요소들을 TileGrid의 왼쪽에서부터 오른쪽으로 순서대로 반영한다.
    - [v] insertLine: 지정된 행에 Line의 요소들을 TileGrid의 오른쪽에서부터 왼쪽으로 순서대로 반영한다.
    - [v] insertLine: 지정된 열에 Line의 요소들을 TileGrid의 위에서부터 아래로 순서대로 반영한다.
    - [v] insertLine: 지정된 열에 Line의 요소들을 TileGrid의 아래에서부터 위로 순서대로 반영한다.
    - [v] hasEmptyTile: 비어있는 타일이 있으면 true를 반환한다.
    - [v] hasEmptyTile: 비어있는 타일이 없으면 false를 반환한다.
    - [v] contains: 찾을 타일이 TileGrid 안에 있으면 true를 반환한다.
    - [v] contains: 찾을 타일이 TileGrid 없으면 false를 반환한다.
    - [v] hasEmptyOrSameAdjacentValue: 0인 타일이 존재하면 이동 가능한 것으로 판단한다.
    - [v] hasEmptyOrSameAdjacentValue: 우측에 있는 타일과 동일한 숫자를 가진다면 이동 가능한 것으로 판단한다.
    - [v] hasEmptyOrSameAdjacentValue: 하단에 있는 타일과 동일한 숫자를 가진다면 이동 가능한 것으로 판단한다.
    - [v] hasEmptyOrSameAdjacentValue: 0인 타일이 없으며, 우,하 방향으로 동일한 타일이 없으면 이동 불가능한 것으로 판단한다.

- `MoveDirection`
    - [v] toBoardPosition: UP인 경우, 1차원 인덱스를 특정 열의 '위에서 아래' 방향 2차원 좌표로 변환한다.
    - [v] toBoardPosition: DOWN인 경우, 1차원 인덱스를 특정 열(Col)의 '아래에서 위' 방향 2차원 좌표로 변환한다.
    - [v] toBoardPosition: LEFT 인 경우, 1차원 인덱스를 특정 행의 '왼쪽에서 오른쪽' 방향 2차원 좌표로 변환한다.
    - [v] toBoardPosition: RIGHT인 경우, 1차원 인덱스를 특정 행의 '오른쪽에서 왼쪽' 방향 2차원 좌표로 변환한다.
    - [v] from: 대소문자 구분 없이 w,a,s,d에 대한 Direction을 반환한다.
    - [v] from: w,a,s,d가 아닌 문자가 입력된 경우 GameException을 던진다.

- `GameLevel`
    - [v] fromOrdinal: 입력받은 ordinal에 해당하는 GameLevel을 반환한다.
    - [v] fromOrdinal: 입력받은 ordinal이 GameLevel의 상수 수를 초과하면 GameException을 던진다.
    - [v] fromOrdinal: 입력받은 ordinal이 음수일 경우 GameException을 던진다.

- `GameStatus`
    - [v] GameStatus: 초기 생성 시 게임 상태는 IN_PROGRESS이고 이동 횟수는 0이다.
    - [v] updateWith: 목표 숫자를 달성하면 게임 상태가 COMPLETED로 변경된다.
    - [v] updateWith: 더 이상 이동할 수 없으면 게임 상태가 FAILED로 변경된다.
    - [v] updateWith: 타일이 이동했다면 이동 횟수가 1 증가한다.
    - [v] updateWith: 타일이 이동하지 않았다면 이동 횟수가 증가하지 않는다.
    - [v] updateWith: 목표 숫자를 달성했다면, 타일이 이동했더라도 이동 횟수가 증가하지 않고 바로 종료된다.

</details>
