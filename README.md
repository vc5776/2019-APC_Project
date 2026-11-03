# 2019 APC 스마트홈 프로젝트

Bluetooth Android 앱과 Arduino 스마트홈 펌웨어 원본 보관본입니다.

- android/bluetooth/: F:\text\bluetooth\bluetooth (MainActivity.java 수정 2020-01-08)
- arduino/smartHome_code/: F:\Arduino\arduino_code_all\smartHome_code\smartHome_code (ino 수정 2019-12-19)

전등 2개의 RGB, 에어컨 표시 LED, 블라인드, 자동/수동 제어와 온습도 수신을 구현하려던 프로젝트입니다. 원본 코드는 수정하지 않았습니다.

## 연동 점검

앱과 펌웨어는 Bluetooth SPP 문자 명령 a~g, o/p, n/m을 사용합니다. 다만 아래 문제로 정상 연동은 미검증입니다.

- 앱은 버튼의 현재 한글 표시를 먼저 전송한 뒤 명령 문자로 바꿉니다. 첫 클릭이 실제 명령을 보내지 않습니다.
- 앱의 빨강/파랑 명령 의미가 펌웨어와 반대입니다.
- 앱의 블라인드 열기/닫기 명령 의미도 펌웨어와 반대입니다.
- 최신 Android 권한 대응, 빌드 및 실기기/회로 연동 검증이 필요합니다.

펌웨어 기준: c/b/a=전등1 빨강/초록/파랑, f/e/d=전등2 빨강/초록/파랑, g=에어컨 표시 LED, o=블라인드 열기, p=닫기, n=자동, m=수동.

빌드 캐시·IDE 개인 설정·local.properties·서명 키·컴파일 결과 파일은 제외했습니다. USB 원본은 그대로 유지했습니다.
