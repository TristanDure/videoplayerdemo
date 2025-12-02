package edu.hrbeu.videoplayerdemo; // 注意：这里要换成你自己的包名

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private VideoView videoView;
    private Button btnPlay;
    private Button btnPause;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. 初始化控件
        videoView = findViewById(R.id.video_view);
        btnPlay = findViewById(R.id.btn_play);
        btnPause = findViewById(R.id.btn_pause);

        // 2. 设置视频路径
        // 这是加载 res/raw 目录下视频的标准写法
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.sample_video;
        Uri uri = Uri.parse(videoPath);
        videoView.setVideoURI(uri);

        // 3. 设置播放按钮的点击事件
        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!videoView.isPlaying()) {
                    videoView.start(); // 开始播放
                }
            }
        });

        // 4. 设置暂停按钮的点击事件
        btnPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (videoView.isPlaying()) {
                    videoView.pause(); // 暂停播放
                }
            }
        });
    }

    // (可选，但强烈推荐) 添加生命周期管理，防止退出后视频还在后台播放
    @Override
    protected void onPause() {
        super.onPause();
        if (videoView.isPlaying()) {
            videoView.pause(); // 如果 Activity 不可见，暂停视频
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // 如果需要，可以在这里恢复播放，但通常让用户自己点击播放更好
    }
}
