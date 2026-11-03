#include <SoftwareSerial.h>
#include <Servo.h>
#include <Wire.h>
#include "LiquidCrystal_I2C.h"
#include "DHT.h"
#include "melody.h"
//#include "emotion.h"
//#include "dustSensor_kocoa.h"

//dustSensor_kocoa PM; // 미세먼지테스트

DHT dht(dhtPin, DHT11);
LiquidCrystal_I2C lcd(lcdAddr, 16, 2);
SoftwareSerial BTSerial(4, 5);    //uno
//SoftwareSerial BTSerial(18, 19);     //mega
Servo myservo;

unsigned long previousMillis = 0;

boolean blind = OFF;
boolean TV = OFF;

/*
int pm10;
int pm25;
int pm1;
*/
// 현재 LED의 상태를 저장하는 배열. 0일경우 OFF, 1일 경우 ON
byte sensor[] = {0, 0, 0, 0, 0, 0, 0};

float temperature = 0;
float humidity = 0;

void setup() {
  //PM.begin(16, 17);    // 미세먼지 테스트 핀
  BTSerial.begin(9600);
  dht.begin();
  lcd.init();
  // 모든 LED핀을 출력모드로 설정
  for (int i = 7; i <= 13; i++) {
    pinMode(i, OUTPUT);
  }
}

int phone=0;

void loop() {
  if (BTSerial.available()) {
    char input = BTSerial.read();

    switch (input) {
      case 'c':                          //RGB LED Red
        setToggle(ledR1, sensor[0]);
        break;

      case 'b':                          //RGB LED Green
        setToggle(ledG1, sensor[1]);
        break;

      case 'a':                          //RGB LED Blue
        setToggle(ledB1, sensor[2]);
        break;

      case 'f':                          //RGB LED1 Red
        setToggle(ledR2, sensor[3]);
        break;

      case 'e':                          //RGB LED1 Green
        setToggle(ledG2, sensor[4]);
        break;

      case 'd':                          //RGB LED1 Blue
        setToggle(ledB2, sensor[5]);
        break;

      case 'g':                          //aircon LED
        setToggle(led, sensor[6]);
        break;
      case 'o':                          //text1
        ascMelody();
        moveBlind(blindOpen);
        blind = ON;
        break;
      case 'p':                          //text2
        ascMelody();
        moveBlind(blindClose);
        blind = OFF;
        break;
      case 'n':                          // 자동모드
        phone=0;
        break;
      case 'm':                          // 수동모드
        phone=1;
        break;
    }
  }


  //================2초마다 온습도 측정================//
  unsigned long currentMillis = millis();
  if (currentMillis - previousMillis >= interval) {   //interval(2s)마다 온습도 측정
    previousMillis = currentMillis;
    temperature = dht.readTemperature();
    humidity = dht.readHumidity();

    //====================미세먼지=========================//

    //1
/*
    int data = PM.pm10Value();
    Serial.println(data);

    BTSerial.write(2);
    BTSerial.print("미세먼지");
    BTSerial.print(data);
    if (data >= 100)
      BTSerial.println(" ug");
    else if (data >= 10)
      BTSerial.println(" ug ");
    else
      BTSerial.println(" ug  ");


    pm10 = PM.pm10Value();
    pm25 = PM.pm25Value();
    pm1 = PM.pm1Value();

    BTSerial.print("PM10 Dust : ");
    BTSerial.println(pm10);
    BTSerial.print("PM2.5 Dust : ");
    BTSerial.println(pm25);
    BTSerial.print("PM1 Dust : ");
    BTSerial.println(pm1);
    BTSerial.println();
*/
    //====================미시먼지 끝=======================//

    //==============온도 습도 전송===============//
    BTSerial.print("온도");
    BTSerial.println(temperature);
    BTSerial.print("습도");
    BTSerial.print(humidity);
    BTSerial.println("%");
    //==============온도 습도 전송===============//

    if (TV == ON) {                                  //TV가 ON상태이면 온습도 값 갱신
      lcd.setCursor(0, 0);
      lcd.print("Temp : ");
      lcd.print(temperature);
      lcd.setCursor(0, 1);
      lcd.print("humi : ");
      lcd.print(humidity);
    }
  }
  //===================================================//



  //====================미세먼지=========================//
/*
  int data = PM.pm10Value();
  Serial.println(data);

  BTSerial.write(2);
  BTSerial.print("미세먼지");
  BTSerial.println(data);
  if (data >= 100)
    BTSerial.print(" ug");
  else if (data >= 10)
    BTSerial.print(" ug ");
  else
    BTSerial.print(" ug  ");
*/
  //====================미시먼지 끝=======================//




  //=======================블라인드 제어 테스트==========================//
  /*if (BTSerial.available()){
    char input = BTSerial.read();

    if(input == 'o'){
      int cdsVal = 0;
      int refVal=cdsVal;
      if (cdsVal > refVal && blind == OFF) {      //현재 어둡고, 블라인드가 닫혀있다면 블라인드 Open
        ascMelody();
        moveBlind(blindOpen);
        blind = ON;
        delay(300);
      }
      else if (cdsVal < refVal && blind == ON) {   //현재 밝고, 블라인드가 열려있다면 블라인드 Close
        dscMelody();
        moveBlind(blindClose);
        blind = OFF;
        delay(300);
      }
      
      }
    else if(input == 'p'){
      int cdsVal = analogRead(cdsPin);
      if (cdsVal > refVal && blind == OFF) {      //현재 어둡고, 블라인드가 닫혀있다면 블라인드 Open
        ascMelody();
        moveBlind(blindOpen);
        blind = ON;
        delay(300);
      }
      else if (cdsVal < refVal && blind == ON) {   //현재 밝고, 블라인드가 열려있다면 블라인드 Close
        dscMelody();
        moveBlind(blindClose);
        blind = OFF;
        delay(300);
      }
      
      }
    
  }*/
  //=======================블라인드 제어 테스트==========================//





  //================블라인드 제어================//   기본은 0으로 됨,   수동(폰으로 조작) phone=1  ,,  자동 phone=0
  int cdsVal = analogRead(cdsPin);
  if (cdsVal < 500 && blind == OFF && phone==0) {      //현재 어둡고, 블라인드가 닫혀있다면 블라인드 close  동작 하지말고
    //ascMelody(); 
    //moveBlind(blindClose);  //테스트
    //blind = OFF;   //테스트
    //moveBlind(blindClose);
    //blind = OFF;
    delay(300);
  }
  else if (cdsVal < 500 && blind == ON && phone==0) {      //현재 어둡고, 블라인드가 닫혀있다면 블라인드 Open
    ascMelody();
    moveBlind(blindClose);
    blind = OFF;
    delay(300);
  }
  else if (cdsVal >= 500 && blind == ON && phone==0) {   //현재 밝고, 블라인드가 열려있다면 동작 하지말고
    //dscMelody();
    //moveBlind(blindOpen);    //테스트
    //blind = ON;    //테스트
    //moveBlind(blindOpen);
    //blind = ON;
    delay(300);
  }
  else if (cdsVal >= 500 && blind == OFF && phone==0) {   //현재 밝고, 블라인드가 열려있다면 블라인드 Close
    dscMelody();
    moveBlind(blindOpen);
    blind = ON;
    delay(300);
  }
  /*
  else 
  {  
    delay(300);
  }
  */
 /*   int cdsVal = analogRead(cdsPin);
  if (cdsVal > refVal && blind == OFF) {      //현재 어둡고, 블라인드가 닫혀있다면 블라인드 Open
    ascMelody();
    moveBlind(blindOpen);
    blind = ON;
    delay(300);
  }
  else if (cdsVal > refVal && blind == ON) {      //현재 어둡고, 블라인드가 닫혀있다면 블라인드 Open
    ascMelody();
    moveBlind(blindOpen);
    blind = ON;
    delay(300);
  }
  else if (cdsVal < refVal && blind == ON) {   //현재 밝고, 블라인드가 열려있다면 블라인드 Close
    dscMelody();
    moveBlind(blindClose);
    blind = OFF;
    delay(300);
  }  */
  //================블라인드 제어 끝================//





  //================TV 제어================//
  int IRval = analogRead(IRPin);
  if (IRval < 100 && TV == ON) {          //TV가 켜져있고, 거리가 가깝다면 TV OFF
    TV = OFF;
    lcd.clear();
    lcd.noBacklight();
  }

  else if (IRval > 900 && TV == OFF) {    //TV가 꺼져있고, 거리가 멀다면 TV ON
    TV = ON;
    lcd.backlight();
  }
  //================TV 제어 끝================//
}




//LED 토글함수
void setToggle(int PIN, byte& stat) {
  if (stat == OFF) {
    digitalWrite(PIN, HIGH);
    stat = ON;
  }
  else {
    digitalWrite(PIN, LOW);
    stat = OFF;
  }
}

//블라인드 제어
void moveBlind(int angle) {
  myservo.attach(servoPin);
  myservo.write(angle);
  delay(300);
  myservo.detach();
}
