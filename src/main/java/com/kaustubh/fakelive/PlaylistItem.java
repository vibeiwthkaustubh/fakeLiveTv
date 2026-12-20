package com.kaustubh.fakelive;

public class PlaylistItem {  //

   private final int id ;
   private final String type;
   private final String title;
   private final String url;
   private final int durationSeconds;
   private final int startOffsetSeconds;

    public PlaylistItem(int id, String type, String title, String url, int durationSeconds, int startOffSeconds) {
        this.id = id;
        this.type = type;
        this.title = title;
        this.url = url;
        this.durationSeconds = durationSeconds;
        this.startOffsetSeconds = startOffSeconds;
    }

    public int getId() {
        return id;
    }



    public String getType() {
        return type;
    }


    public String getTitle() {
        return title;
    }



    public String getUrl() {
        return url;
    }



    public int getDurationSeconds() {
        return durationSeconds;
    }



    public int getStartOffsetSeconds() {
        return startOffsetSeconds;
    }


}
