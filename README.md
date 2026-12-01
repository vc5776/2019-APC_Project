# 2019 APC 스마트홈

Android 앱과 Bluetooth로 연결해 집 안의 조명·에어컨·블라인드를 제어하고, 온습도를 확인하는 Arduino 스마트홈 프로젝트다.
조도 센서로 블라인드를 자동 개폐하고, 적외선 센서로 사람이 다가오면 TV(LCD)를 켜고 끈다.

## 시스템 구성

```
Android 앱  ⇄  Bluetooth (SPP, 9600bps)  ⇄  Arduino 스마트홈
```

| 구성 요소 | 역할 |
|---|---|
| Android 앱 | 블루투스 연결, 조명·가구 제어 명령 전송, 온습도 수신 표시 |
| Arduino | 명령 수신 후 LED·서보 제어, 센서 측정, 온습도 전송 |

## 주요 기능

| 기능 | 설명 |
|---|---|
| 전등 제어 | 전등 2개의 RGB 색상(빨강 · 초록 · 파랑)을 각각 켜고 끄기 |
| 에어컨 | 에어컨 표시 LED 켜기 / 끄기 |
| 블라인드 | 서보 모터로 블라인드 열기 / 닫기, 동작 시 알림음 |
| 자동 모드 | 조도 센서 기준으로 밝으면 블라인드를 열고, 어두우면 닫음 |
| 온습도 | 2초마다 측정해 앱으로 전송하고 LCD에 표시 |
| TV 제어 | 적외선 센서로 거리를 감지해 가까우면 TV(LCD) 끄기, 멀어지면 켜기 |

## 앱 화면

화면 1개에 기능별 버튼이 모여 있다.

| 영역 | 구성 |
|---|---|
| 블루투스 | `블루투스 ON`, `블루투스 OFF`, 상태 표시, `연결하기` (페어링된 장치 목록에서 선택) |
| 전등1 | `빨간`, `초록`, `파랑` |
| 전등2 | `빨간`, `초록`, `파랑` |
| 집안 가구 제어 | `에어컨`, `열기`, `닫기`, `자동`, `수동` |
| 수신 데이터 | 아두이노에서 받은 온도·습도 표시 |

## Bluetooth 명령

앱이 한 글자 명령을 보내면 아두이노가 해당 동작을 수행한다.

| 명령 | 동작 |
|:---:|---|
| `c` / `b` / `a` | 전등1 빨강 / 초록 / 파랑 켜기·끄기 |
| `f` / `e` / `d` | 전등2 빨강 / 초록 / 파랑 켜기·끄기 |
| `g` | 에어컨 LED 켜기·끄기 |
| `o` | 블라인드 열기 |
| `p` | 블라인드 닫기 |
| `n` | 자동 모드 |
| `m` | 수동 모드 |

아두이노 → 앱: 2초마다 `온도<값>` / `습도<값>%` 전송

## 하드웨어

| 부품 | 핀 |
|---|---|
| Arduino Uno | — |
| Bluetooth 모듈 | D4 (RX), D5 (TX) — SoftwareSerial |
| 온습도 센서 DHT11 | D3 |
| 조도 센서 (CDS) | A0 |
| 적외선 장애물 감지 센서 | A1 |
| 피에조 부저 | D2 |
| 서보 모터 (블라인드) | D6 — 열림 180° / 닫힘 90° |
| 에어컨 표시 LED | D7 |
| RGB LED 1 (전등1) | D8 (R), D9 (G), D10 (B) |
| RGB LED 2 (전등2) | D11 (R), D12 (G), D13 (B) |
| I2C LCD 16×2 | SDA / SCL (주소 0x27) |

핀 번호와 기준값은 `arduino/smartHome_code/setting.h`에서 바꿀 수 있다.

## 개발 환경

| 구분 | 내용 |
|---|---|
| 앱 | Java, Android (최소 API 15 / 대상·컴파일 API 29), Android Gradle Plugin 3.5.1 |
| 펌웨어 | Arduino (C++), SoftwareSerial, Servo, Wire, DHT, LiquidCrystal_I2C |

## 프로젝트 구조

```
android/bluetooth/                        # Android 앱
└── app/src/main/
    ├── java/com/example/bluetooth/
    │   └── MainActivity.java             # 블루투스 연결, 명령 전송, 데이터 수신
    └── res/layout/activity_main.xml      # 앱 화면
arduino/smartHome_code/                   # Arduino 펌웨어
├── smartHome_code.ino                    # 메인 스케치
├── setting.h                             # 핀 번호, 기준값 설정
├── melody.h                              # 부저 알림음
├── DHT.h / DHT.cpp                       # 온습도 센서 라이브러리
└── LiquidCrystal_I2C.h / .cpp            # I2C LCD 라이브러리
```
