package com.kaustubh.fakelive;

import java.util.List;

public record PlaybackPlan(
        PlaylistItem movie,
        boolean adsEnabled,
        List<AdBreak> adBreaks
) {}