# 로또
## 진행 방법
* 로또 요구사항을 파악한다.
* 요구사항에 대한 구현을 완료한 후 자신의 github 아이디에 해당하는 브랜치에 Pull Request(이하 PR)를 통해 코드 리뷰 요청을 한다.
* 코드 리뷰 피드백에 대한 개선 작업을 하고 다시 PUSH한다.
* 모든 피드백을 완료하면 다음 단계를 도전하고 앞의 과정을 반복한다.

## 온라인 코드 리뷰 과정
* [텍스트와 이미지로 살펴보는 온라인 코드 리뷰 과정](https://github.com/next-step/nextstep-docs/tree/master/codereview)


## 로또 TODO LIST

### Lotto
- [x] 로또 객체는 1~45 외의 숫자를 가질 수 없다. (1, 45 → 성공 / 0, 46 → 실패) (LottoNumber가 검증)
- [x] 로또 객체는 6개만 가질 수 있다. (5개 → 실패, 7개 → 실패)
- [x] 로또 객체는 중복된 수를 가질 수 없다. (1, 1, 2, 3, 4, 5 → 실패)
- [x] 당첨 로또와의 일치 개수를 알 수 있다. ([1,2,3,4,5,6] vs [1,2,3,7,8,9] → 3)
- [x] 로또 번호를 포함하는지 알 수 있다. ([1~6], 3 → true / 7 → false)

### LottoNumber
- [x] 1~45 사이의 숫자로 로또 번호를 만들 수 있다. (1, 45 → 성공)
- [x] 1~45 밖의 숫자는 예외 (0, 46 → 실패)
- [x] 같은 숫자면 같은 로또 번호다. (3 과 3 → 같음, 3 과 4 → 다름)
- [x] 숫자 그대로 출력된다. (7 → "7")

### LottoNumberGenerator
#### 고민요소 : 유효한 테스트 작성이 맞는지 고민됨, shuffle은 랜덤하다. 
- [x] 생성한 숫자는 6개다.
- [x] 생성한 숫자에는 중복이 없다.
- [x] 생성한 숫자는 오름차순이다.

### Money
#### 금액(상금, 총 상금, 구입 금액)을 int/long 대신 하나의 타입으로 포장
- [x] 금액은 0 이상이다. (0 → 성공 / -1 → 실패)
- [x] 금액끼리 더할 수 있다. (5000 + 50000 → 55000)
- [x] 금액끼리 나눌 수 있다. (5000 / 1000 → 5.0)
- [x] 같은 금액이면 같은 Money다. (5000 과 5000 → 같음)
- [x] 금액에 장수를 곱할 수 있다. (1000 × 14 → 14000)
- [x] 다른 금액보다 적은지 알 수 있다. (500 < 1000 → true / 1000 < 1000 → false)
- [x] 다른 금액으로 나누어떨어지는지 알 수 있다. (14000 / 1000 → true / 14500 / 1000 → false)
- [x] 금액끼리 뺄 수 있다. (14000 - 3000 → 11000 / 3000 - 5000 → 실패)

### Rank
- [x] 당첨 번호 0~2개 일치 꽝 (0, false → 꽝 / 2, false → 꽝 / 2, true → 꽝)
- [x] 당첨 번호 3개 일치 5등, 5_000원 당첨 (3, false → 5등 / 3, true → 5등)
- [x] 당첨 번호 4개 일치 4등, 50_000원 당첨 (4, false → 4등 / 4, true → 4등)
- [x] 당첨 번호 5개 일치 + 보너스 볼 불일치 3등, 1_500_000원 당첨 (5, false → 3등)
- [x] 당첨 번호 5개 일치 + 보너스 볼 일치 2등, 30_000_000원 당첨 (5, true → 2등)
- [x] 당첨 번호 6개 일치 1등, 2_000_000_000원 당첨 (6, false → 1등)

### WinningLotto
- [x] 보너스 볼은 당첨 번호 6개와 다른 숫자이다. ([1~6] + 6 → 실패 / [1~6] + 7 → 성공)
- [x] 보너스 볼은 1~45 외의 숫자를 가질 수 없다. ([1~6] + 0 → 실패 / [1~6] + 46 → 실패) (LottoNumber가 검증)
- [x] 내 로또의 등수를 알려준다. ([1~6] + 7 기준: [1,2,3,4,5,7] → 2등 / [1,2,3,4,5,8] → 3등 / [1~6] → 1등)

### PurchaseAmount
- [x] 구입 금액으로 만들 수 있다. (1000, 14000 → 성공)
- [x] 구입 금액이 1000원 미만이면 예외 (500 → 실패, 0 → 실패) (직접 정한 부분)
- [x] 구입 금액이 1000원 단위가 아니면 예외 (14500 → 실패) (직접 정한 부분)
- [x] 살 수 있는 로또 장수를 알 수 있다. (14000 → 14장, 1000 → 1장)

### LottoCount
#### PurchaseAmount가 수동 장수까지 맡던 것을 분리 (금액은 PurchaseAmount, 장수는 LottoCount)
- [x] 수동 장수가 0 미만이면 예외 (14장 중 수동 -1장 → 실패)
- [x] 수동 장수가 전체 장수보다 많으면 예외 (14장 중 수동 15장 → 실패)
- [x] 자동 장수를 알 수 있다. (14장 중 수동 3장 → 자동 11장 / 수동 0장 → 14장 / 수동 14장 → 0장)

### Lottos
#### 생성 책임은 LottosGenerator로 분리하고, Lottos는 만들어진 로또 목록만 담당 (리뷰 반영)
- [x] 로또 목록으로 만들 수 있다. ([1~6], [7~12] → 2장)
- [x] 6개 숫자가 모두 같은 로또도 중복으로 가질 수 있다. ([1~6], [1~6] → 2장) (직접 정한 부분)
- [x] 로또 목록이 비어 있으면 예외 ([] → 실패) (직접 정한 부분)
- [x] 당첨 로또(보너스 볼 포함)와 맞춰 본 결과를 만든다. ([1,2,3,4,5,7] vs [1~6] + 7 → 2등 1장)

### LottosGenerator
#### 로또 생성 방식을 인터페이스로 분리: 생성 방식이 바뀌어도 사용하는 쪽은 generate(금액)만 호출

#### AutoLottosGenerator
- [x] 받은 금액만큼 자동 로또를 만든다. (14000원 → 14장 / 1000원 → 1장)
- [x] 받은 금액이 0원이면 만들지 않는다. (0원 → 0장)

#### ManualLottosGenerator
- [x] 입력받은 수동 로또를 순서대로 돌려준다. ([1~6], [7~12] → 2장, 첫 장은 [1~6])
- [x] 수동 구매 비용이 받은 금액보다 크면 예외 (1000원에 수동 2장 → 실패)

#### CompositeLottosGenerator
- [x] 생성기를 순서대로 실행하고 남은 금액을 다음 생성기에 넘긴다. (5000원, 수동 [1~6] 1장 → 자동: 5장, 첫 장은 [1~6])
- [x] 자동을 먼저 실행하면 남은 금액이 없어 수동 생성에서 예외 (5000원, 자동 → 수동 1장: 실패)

### LottoResult
#### 장마다 등수 판정은 WinningLotto, LottoResult는 등수 집계만 담당
- [x] 등수별 로또 장수를 알 수 있다. (5등 1장 → 1, 4등 없음 → 0)
- [x] 총 상금을 알 수 있다. (5등 1장 → 5000원)
- [x] 2등도 총 상금에 포함된다. (2등 1장 → 30000000원)
- [x] 총 상금은 long으로 계산한다. (1등 2장 → 4000000000원) (직접 정한 부분) (Money가 담당)
- [x] 구입 장수로 구입 금액을 계산해 수익률을 만든다. (5등 1장 → 1000원 기준 5.0)
- [x] 등수 목록이 비어 있으면 예외 ([] → 실패) (직접 정한 부분)

### ProfitRate
#### 수익률 계산(버림)과 손해 판단을 ResultView에서 도메인으로 이동
- [x] 수익률은 총 상금 / 구입 금액이고, 소수 둘째 자리 아래는 버린다. (5000 / 14000 → 0.35)
- [x] 당첨 금액이 없으면 수익률은 0이다. (0 / 14000 → 0.0)
- [x] 수익률이 1 미만이면 손해다. (5000 / 14000 → 손해 / 14000 / 14000 → 손해 아님)

### LottoApplication
- [x] 입력(보너스 볼 포함) → 도메인 → 출력을 연결한다. (로직 없이 호출만, 단위 테스트 제외)
- [x] 잘못된 값을 입력하면 에러 메시지를 출력하고 다시 입력받는다. (1500원, 수동 15장, 번호 46, 빈 입력 → 재입력) (UI, 단위 테스트 제외)

### UI
#### InputView
- [x] 구입 금액을 입력받는다. (UI, 단위 테스트 제외)
- [x] 수동으로 구매할 로또 수를 입력받는다. ("3") (UI, 단위 테스트 제외)
- [x] 수동으로 구매할 번호를 장수만큼 한 줄에 한 장씩 입력받는다. ("8, 21, 23, 41, 42, 43") (UI, 단위 테스트 제외)
- [x] 지난 주 당첨 번호를 입력받는다. ("1, 2, 3, 4, 5, 6") (UI, 단위 테스트 제외)
- [x] 보너스 볼 번호를 1개 입력받는다. ("7") (UI, 단위 테스트 제외)

#### ResultView
- [x] 수동/자동 구매 장수를 출력한다. ("수동으로 3장, 자동으로 11개를 구매했습니다.") (UI, 단위 테스트 제외)
- [x] 구매한 로또 번호를 한 줄에 한 장씩 출력한다. ("[8, 21, 23, 41, 42, 43]") (UI, 단위 테스트 제외)
- [x] 당첨 통계를 5등 → 1등 순서로 출력한다. 0장인 등수도 출력한다. ("4개 일치 (50000원)- 0개") (UI, 단위 테스트 제외)
- [x] 2등은 보너스 볼 일치를 함께 출력한다. ("5개 일치, 보너스 볼 일치(30000000원) - 0개") (UI, 단위 테스트 제외)
- [x] 총 수익률을 출력한다. ("총 수익률은 0.35입니다.") (UI, 단위 테스트 제외)

## 객체 관계

```mermaid
classDiagram
    direction LR

    class Lottos {
        -List~Lotto~ lottos
        +match(WinningLotto) LottoResult
    }
    class Lotto {
        -List~LottoNumber~ numbers
        +matchCount(Lotto) int
        +contains(LottoNumber) boolean
    }
    class LottoNumber {
        -int number
        +valueOf(int)$ LottoNumber
    }
    class WinningLotto {
        -Lotto winningNumbers
        -LottoNumber bonusNumber
        +rank(Lotto) Rank
    }
    class Rank {
        <<enumeration>>
        MISS, FIFTH, FOURTH, THIRD, SECOND, FIRST
        +from(int, boolean) Rank
    }
    class LottoResult {
        -List~Rank~ ranks
        +countOf(Rank) int
        +profitRate() ProfitRate
    }
    class Money {
        -long value
        +plus(Money) Money
        +divide(Money) double
        +minus(Money) Money
    }
    class ProfitRate {
        -double rate
        +isLoss() boolean
    }
    class LottoNumberGenerator {
        +generate() List~LottoNumber~
    }
    class PurchaseAmount {
        -Money amount
        +lottoCount() int
    }
    class LottosGenerator {
        <<interface>>
        +generate(Money) List~Lotto~
    }
    class AutoLottosGenerator
    class ManualLottosGenerator {
        -List~Lotto~ manualLottos
    }
    class CompositeLottosGenerator {
        -List~LottosGenerator~ generators
    }
    class LottoCount {
        -int totalCount
        -int manualCount
        +manualCount() int
        +autoCount() int
    }

    Lottos "1" *-- "1..*" Lotto
    Lotto "1" *-- "6" LottoNumber
    WinningLotto --> Lotto : 당첨 번호
    WinningLotto --> LottoNumber : 보너스 볼
    WinningLotto ..> Rank : 판정
    Lottos ..> WinningLotto : 맞춰 봄
    Lottos ..> LottoResult : 생성
    LottoResult --> Rank : 집계
    LottoResult ..> ProfitRate : 생성
    Rank --> Money : 상금
    LottoResult ..> Money : 총 상금 합계
    PurchaseAmount --> Money : 구입 금액
    LottosGenerator <|.. AutoLottosGenerator
    LottosGenerator <|.. ManualLottosGenerator
    LottosGenerator <|.. CompositeLottosGenerator
    CompositeLottosGenerator o-- LottosGenerator : 순서대로 실행
    AutoLottosGenerator ..> LottoNumberGenerator : 번호 생성
    LottosGenerator ..> Lotto : 생성
    LottoCount ..> PurchaseAmount : 전체 장수
```
