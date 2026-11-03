package com.example.bluetooth;             // package 선언


//Using the package_Start
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ImageView;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
//Using the package_End


public class MainActivity extends AppCompatActivity {          //AppCompatActivity라는 superclass를 상속받아 MainActivity라는 subclass를 선언한다.

    //=====================변수 선언 start======================//
    TextView mTvBluetoothStatus;    //블루투스 활성화 비활성화 상태체크
    TextView mTvReceiveData;    //아두이노 블루투스 데이터 받기
    TextView mTvSendData;       //보내고 싶은 텍스트 치는곳
    Button mBtnBluetoothOn;   //블루투스 키기
    Button mBtnBluetoothOff;     //블루투스 끄기
    Button mBtnConnect;       //블루투스 연결하기
    Button mBtnSendData;       //데이터 전송


    Button mBtnSendData1;     //테스트 "a"
    Button mBtnSendData2;     //테스트 "b"
    Button mBtnSendData3;     //테스트 "c"
    Button mBtnSendData4;     //테스트 "d"
    Button mBtnSendData5;     //테스트 "e"
    Button mBtnSendData6;     //테스트 "f"
    Button mBtnSendData7;     //테스트 "w1"
    Button mBtnSendData8;     //테스트 "w2"
    Button mBtnSendData9;     //테스트 "g"
    Button mBtnSendData10;     //테스트 "o"
    Button mBtnSendData11;     //테스트 "p"
    Button mBtnSendData12;     //테스트 "n"
    Button mBtnSendData13;     //테스트 "m"


    BluetoothAdapter mBluetoothAdapter;
    Set<BluetoothDevice> mPairedDevices;
    List<String> mListPairedDevices;

    Handler mBluetoothHandler;
    ConnectedBluetoothThread mThreadConnectedBluetooth;
    BluetoothDevice mBluetoothDevice;
    BluetoothSocket mBluetoothSocket;

    //=====================변수 선언 end======================//

    //=====================상수 선언 =========================//
    final static int BT_REQUEST_ENABLE = 1;
    final static int BT_MESSAGE_READ = 2;
    final static int BT_CONNECTING_STATUS = 3;
    final static UUID BT_UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");      // 아두이노 전용 주소 + 스마트폰으로 바꿀시 "final static UUID BT_UUID = UUID.fromString(“8CE255C0-200A-11E0-AC64-0800200C9A66”);" 사용
    //=====================상수 선언 끝 ======================//


    //=====================버튼을 눌렀을때 작동하는 이벤트 구현======================//
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        mTvBluetoothStatus = (TextView)findViewById(R.id.tvBluetoothStatus);
        mTvReceiveData = (TextView)findViewById(R.id.tvReceiveData);   //아두이노 데이터 받기
        //mTvSendData =  (EditText) findViewById(R.id.tvSendData); //뭐니? 텍스트 데이터 전송
        mBtnBluetoothOn = (Button)findViewById(R.id.btnBluetoothOn);    //블루투스 온
        mBtnBluetoothOff = (Button)findViewById(R.id.btnBluetoothOff);     //블루투스 오프
        mBtnConnect = (Button)findViewById(R.id.btnConnect);    //뭐야"?  텍스트 데이터 전송 버튼
        //mBtnSendData = (Button)findViewById(R.id.btnSendData);    //뭐지??블루투스 데이터 전송

        mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();

        mBtnSendData1 = (Button)findViewById(R.id.btnSendData1); //테스트 "a"
        mBtnSendData2 = (Button)findViewById(R.id.btnSendData2); //테스트 "b"
        mBtnSendData3 = (Button)findViewById(R.id.btnSendData3); //테스트 "c"
        mBtnSendData4 = (Button)findViewById(R.id.btnSendData4); //테스트 "d"
        mBtnSendData5 = (Button)findViewById(R.id.btnSendData5); //테스트 "e"
        mBtnSendData6 = (Button)findViewById(R.id.btnSendData6); //테스트 "f"
        //mBtnSendData7 = (Button)findViewById(R.id.btnSendData7); //테스트 "f"
        //mBtnSendData8 = (Button)findViewById(R.id.btnSendData8); //테스트 "f"
        mBtnSendData9 = (Button)findViewById(R.id.btnSendData9); //테스트 "f"
        mBtnSendData10 = (Button)findViewById(R.id.btnSendData10); //테스트 "f"
        mBtnSendData11 = (Button)findViewById(R.id.btnSendData11); //테스트 "f"
        mBtnSendData12 = (Button)findViewById(R.id.btnSendData12); //테스트 "n"
        mBtnSendData13 = (Button)findViewById(R.id.btnSendData13); //테스트 "m"



        //테스트 "a"
        mBtnSendData1.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                mThreadConnectedBluetooth.write(mBtnSendData1.getText().toString());
                mBtnSendData1.setText("a");
                //mBtnSendData1.setText("빨간");
            }
        });





        //테스트 "b"
        mBtnSendData2.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                mThreadConnectedBluetooth.write(mBtnSendData2.getText().toString());
                mBtnSendData2.setText("b");
            }
        });





        //테스트 "c"
        mBtnSendData3.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                mThreadConnectedBluetooth.write(mBtnSendData3.getText().toString());
                mBtnSendData3.setText("c");
            }
        });




        //테스트 "d"
        mBtnSendData4.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                mThreadConnectedBluetooth.write(mBtnSendData4.getText().toString());
                mBtnSendData4.setText("d");
            }
        });





        //테스트 "e"
        mBtnSendData5.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                mThreadConnectedBluetooth.write(mBtnSendData5.getText().toString());
                mBtnSendData5.setText("e");
            }
        });

        //테스트 "f"
        mBtnSendData6.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                mThreadConnectedBluetooth.write(mBtnSendData6.getText().toString());
                mBtnSendData6.setText("f");
            }
        });


        //테스트 "w1"
        //mBtnSendData7.setOnClickListener(new Button.OnClickListener() {
           // @Override
            //public void onClick(View view) {
                //mThreadConnectedBluetooth.write(mBtnSendData7.getText().toString());
                //mBtnSendData7.setText("w");
        //    }
        //});



        //테스트 "w2"
        //mBtnSendData8.setOnClickListener(new Button.OnClickListener() {
            //@Override
            //public void onClick(View view) {
                //mThreadConnectedBluetooth.write(mBtnSendData8.getText().toString());
                //mBtnSendData8.setText("v");
            //}
        //});



        //테스트 "g"
        mBtnSendData9.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                mThreadConnectedBluetooth.write(mBtnSendData9.getText().toString());
                mBtnSendData9.setText("g");
            }
        });


        //테스트 "o"
        mBtnSendData10.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                mThreadConnectedBluetooth.write(mBtnSendData10.getText().toString());
                mBtnSendData10.setText("o");
            }
        });


        //테스트 "p"
        mBtnSendData11.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                mThreadConnectedBluetooth.write(mBtnSendData11.getText().toString());
                mBtnSendData11.setText("p");
            }
        });

        //테스트 "n"
        mBtnSendData12.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                mThreadConnectedBluetooth.write(mBtnSendData12.getText().toString());
                mBtnSendData12.setText("n");
            }
        });

        //테스트 "m"
        mBtnSendData13.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                mThreadConnectedBluetooth.write(mBtnSendData13.getText().toString());
                mBtnSendData13.setText("m");
            }
        });





        mBtnBluetoothOn.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                bluetoothOn();
            }
        });
        mBtnBluetoothOff.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                bluetoothOff();
            }
        });
        mBtnConnect.setOnClickListener(new Button.OnClickListener() {
            @Override
            public void onClick(View view) {
                listPairedDevices();
            }
        });
        //mBtnSendData.setOnClickListener(new Button.OnClickListener() {
            //@Override
            //public void onClick(View view) {
                //if(mThreadConnectedBluetooth != null) {
                   // mThreadConnectedBluetooth.write(mTvSendData.getText().toString());
                    //mTvSendData.setText("");
                //}
            //}
        //});
        mBluetoothHandler = new Handler(){
            public void handleMessage(android.os.Message msg){
                if(msg.what == BT_MESSAGE_READ){
                    String readMessage = null;
                    try {
                        readMessage = new String((byte[]) msg.obj, "UTF-8");
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                    }
                    mTvReceiveData.setText(readMessage);
                }
            }
        };
    }
    //=====================버튼을 눌렀을때 작동하는 이벤트 구현 끝======================//


    void bluetoothOn() {        // 블루투스 지원기기 판단
        if(mBluetoothAdapter == null) {
            Toast.makeText(getApplicationContext(), "블루투스를 지원하지 않는 기기입니다.", Toast.LENGTH_LONG).show();
        }
        else {
            if (mBluetoothAdapter.isEnabled()) {
                Toast.makeText(getApplicationContext(), "블루투스가 이미 활성화 되어 있습니다.", Toast.LENGTH_LONG).show();
                mTvBluetoothStatus.setText("활성화");
            }
            else {
                Toast.makeText(getApplicationContext(), "블루투스가 활성화 되어 있지 않습니다.", Toast.LENGTH_LONG).show();
                Intent intentBluetoothEnable = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                startActivityForResult(intentBluetoothEnable, BT_REQUEST_ENABLE);
            }
        }
    }
    void bluetoothOff() {        //블루투스 안내문
        if (mBluetoothAdapter.isEnabled()) {
            mBluetoothAdapter.disable();
            Toast.makeText(getApplicationContext(), "블루투스가 비활성화 되었습니다.", Toast.LENGTH_SHORT).show();
            mTvBluetoothStatus.setText("비활성화");
        }
        else {
            Toast.makeText(getApplicationContext(), "블루투스가 이미 비활성화 되어 있습니다.", Toast.LENGTH_SHORT).show();
        }
    }

    //=======================블루투스 활성화 결과를 위한 onActivityResult 메소드===================//
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        switch (requestCode) {
            case BT_REQUEST_ENABLE:
                if (resultCode == RESULT_OK) { // 블루투스 활성화를 확인을 클릭하였다면
                    Toast.makeText(getApplicationContext(), "블루투스 활성화", Toast.LENGTH_LONG).show();
                    mTvBluetoothStatus.setText("활성화");
                } else if (resultCode == RESULT_CANCELED) { // 블루투스 활성화를 취소를 클릭하였다면
                    Toast.makeText(getApplicationContext(), "취소", Toast.LENGTH_LONG).show();
                    mTvBluetoothStatus.setText("비활성화");
                }
                break;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
    void listPairedDevices() {
        if (mBluetoothAdapter.isEnabled()) {
            mPairedDevices = mBluetoothAdapter.getBondedDevices();

            if (mPairedDevices.size() > 0) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setTitle("장치 선택");

                mListPairedDevices = new ArrayList<String>();
                for (BluetoothDevice device : mPairedDevices) {
                    mListPairedDevices.add(device.getName());
                    //mListPairedDevices.add(device.getName() + "\n" + device.getAddress());
                }
                final CharSequence[] items = mListPairedDevices.toArray(new CharSequence[mListPairedDevices.size()]);
                mListPairedDevices.toArray(new CharSequence[mListPairedDevices.size()]);

                builder.setItems(items, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int item) {
                        connectSelectedDevice(items[item].toString());
                    }
                });
                AlertDialog alert = builder.create();
                alert.show();
            } else {
                Toast.makeText(getApplicationContext(), "페어링된 장치가 없습니다.", Toast.LENGTH_LONG).show();
            }
        }
        else {
            Toast.makeText(getApplicationContext(), "블루투스가 비활성화 되어 있습니다.", Toast.LENGTH_SHORT).show();
        }
    }
    void connectSelectedDevice(String selectedDeviceName) {
        for(BluetoothDevice tempDevice : mPairedDevices) {
            if (selectedDeviceName.equals(tempDevice.getName())) {
                mBluetoothDevice = tempDevice;
                break;
            }
        }
        try {
            mBluetoothSocket = mBluetoothDevice.createRfcommSocketToServiceRecord(BT_UUID);
            mBluetoothSocket.connect();
            mThreadConnectedBluetooth = new ConnectedBluetoothThread(mBluetoothSocket);
            mThreadConnectedBluetooth.start();
            mBluetoothHandler.obtainMessage(BT_CONNECTING_STATUS, 1, -1).sendToTarget();
        } catch (IOException e) {
            Toast.makeText(getApplicationContext(), "블루투스 연결 중 오류가 발생했습니다.", Toast.LENGTH_LONG).show();
        }
    }

    private class ConnectedBluetoothThread extends Thread {
        private final BluetoothSocket mmSocket;
        private final InputStream mmInStream;
        private final OutputStream mmOutStream;

        public ConnectedBluetoothThread(BluetoothSocket socket) {
            mmSocket = socket;
            InputStream tmpIn = null;
            OutputStream tmpOut = null;

            try {
                tmpIn = socket.getInputStream();
                tmpOut = socket.getOutputStream();
            } catch (IOException e) {
                Toast.makeText(getApplicationContext(), "소켓 연결 중 오류가 발생했습니다.", Toast.LENGTH_LONG).show();
            }

            mmInStream = tmpIn;
            mmOutStream = tmpOut;
        }
        public void run() {
            byte[] buffer = new byte[1024];
            int bytes;

            while (true) {
                try {
                    bytes = mmInStream.available();
                    if (bytes != 0) {
                        SystemClock.sleep(100);
                        bytes = mmInStream.available();
                        bytes = mmInStream.read(buffer, 0, bytes);
                        mBluetoothHandler.obtainMessage(BT_MESSAGE_READ, bytes, -1, buffer).sendToTarget();
                    }
                } catch (IOException e) {
                    break;
                }
            }
        }
        public void write(String str) {
            byte[] bytes = str.getBytes();
            try {
                mmOutStream.write(bytes);
            } catch (IOException e) {
                Toast.makeText(getApplicationContext(), "데이터 전송 중 오류가 발생했습니다.", Toast.LENGTH_LONG).show();
            }
        }
        public void cancel() {
            try {
                mmSocket.close();
            } catch (IOException e) {
                Toast.makeText(getApplicationContext(), "소켓 해제 중 오류가 발생했습니다.", Toast.LENGTH_LONG).show();
            }
        }
    }


}
