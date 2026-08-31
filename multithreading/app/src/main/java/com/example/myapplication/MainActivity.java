package com.example.myapplication;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ProgressBar p1, p2;
    TextView text1, text2, status, overall, log;
    Button start;

    Handler handler = new Handler(Looper.getMainLooper());

    int a = 0;
    int b = 0;

    boolean thread1Completed = false;
    boolean thread2Completed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Connect XML components
        p1 = findViewById(R.id.progress1);
        p2 = findViewById(R.id.progress2);

        text1 = findViewById(R.id.text1);
        text2 = findViewById(R.id.text2);

        status = findViewById(R.id.status);
        overall = findViewById(R.id.overall);
        log = findViewById(R.id.log);

        start = findViewById(R.id.start);

        start.setOnClickListener(v -> startThreads());
    }

    private void startThreads() {

        start.setEnabled(false);

        a = 0;
        b = 0;

        thread1Completed = false;
        thread2Completed = false;

        p1.setProgress(0);
        p2.setProgress(0);

        text1.setText("Waiting...");
        text2.setText("Waiting...");

        overall.setText("Overall Progress: 0%");

        status.setText("Two Threads Running...");

        log.setText(
                "Thread 1 started\n" +
                        "Thread 2 started\n" +
                        "Both threads are executing simultaneously...\n"
        );

        // Thread 1
        Thread thread1 = new Thread(() -> {

            for (int i = 0; i <= 100; i++) {

                a = i;

                int value = i;

                handler.post(() -> {

                    p1.setProgress(value);

                    text1.setText(
                            "Processing: " + value + "%"
                    );

                    updateOverall();
                });

                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            handler.post(() -> {

                thread1Completed = true;

                log.append(
                        "Thread 1 completed ✓\n"
                );

                checkCompletion();
            });
        });

        // Thread 2
        Thread thread2 = new Thread(() -> {

            for (int i = 0; i <= 100; i++) {

                b = i;

                int value = i;

                handler.post(() -> {

                    p2.setProgress(value);

                    text2.setText(
                            "Processing: " + value + "%"
                    );

                    updateOverall();
                });

                try {
                    Thread.sleep(80);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            handler.post(() -> {

                thread2Completed = true;

                log.append(
                        "Thread 2 completed ✓\n"
                );

                checkCompletion();
            });
        });

        // Start both threads
        thread1.start();
        thread2.start();
    }

    private void updateOverall() {

        int progress = (a + b) / 2;

        overall.setText(
                "Overall Progress: " + progress + "%"
        );
    }

    private void checkCompletion() {

        if (thread1Completed && thread2Completed) {

            overall.setText(
                    "Overall Progress: 100%"
            );

            status.setText(
                    "✓ Both Threads Completed"
            );

            log.append(
                    "All tasks completed successfully!\n"
            );

            start.setEnabled(true);
        }
    }
}