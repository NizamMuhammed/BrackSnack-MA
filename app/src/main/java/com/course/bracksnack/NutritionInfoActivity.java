package com.course.bracksnack;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class NutritionInfoActivity extends AppCompatActivity {

    private RecyclerView recyclerViewArticles, recyclerViewVideos, recyclerViewGuides;
    private ArticleAdapter articleAdapter;
    private VideoAdapter videoAdapter;
    private GuideAdapter guideAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nutrition_info);

        recyclerViewArticles = findViewById(R.id.recyclerViewArticles);
        recyclerViewVideos = findViewById(R.id.recyclerViewVideos);
        recyclerViewGuides = findViewById(R.id.recyclerViewGuides);

        recyclerViewArticles.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewVideos.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewGuides.setLayoutManager(new LinearLayoutManager(this));

        // Static data
        List<Article> articles = new ArrayList<>();
        articles.add(new Article("Understanding Dog Nutrition", "Learn about the essential nutrients your dog needs."));
        articles.add(new Article("Choosing the Right Dog Food", "Tips for selecting the best food for your dog."));

        List<Video> videos = new ArrayList<>();
        videos.add(new Video("Dog Nutrition Basics", "https://youtu.be/ppkBktPF6FI?si=BhUKwVu1McIbDG10", "Introduction to dog nutrition."));
        videos.add(new Video("How to Read Dog Food Labels", "https://youtu.be/arNU1uPV5rs?si=uXPIZkEgl1ik5ccn", "Learn to understand dog food labels."));

        List<Guide> guides = new ArrayList<>();
        guides.add(new Guide("Complete Guide to Dog Nutrition", "https://nap.nationalacademies.org/resource/10668/dog_nutrition_final_fix.pdf", "Comprehensive guide on dog nutrition."));
        guides.add(new Guide("Puppy Nutrition Tips", "https://zachspetshop.com.au/blogs/guides-advice/nutrition-for-puppies#:~:text=A%20balanced%20diet%20for%20puppies,their%20immune%20system%20fighting%20fit.", "Special tips for feeding puppies."));

        // Set up adapters
        articleAdapter = new ArticleAdapter(articles);
        videoAdapter = new VideoAdapter(this,videos);
        guideAdapter = new GuideAdapter(this, guides); // Pass the context here

        recyclerViewArticles.setAdapter(articleAdapter);
        recyclerViewVideos.setAdapter(videoAdapter);
        recyclerViewGuides.setAdapter(guideAdapter);
    }
}
