package com.futsalclub.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.DayOfWeek;
import java.time.LocalTime;

@Entity
@Table(name = "match_classes")
public class MatchClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private DayOfWeek dayOfWeek;

    @Column(nullable = false)
    private LocalTime startsAt;

    @Column(nullable = false, length = 120)
    private String venue;

    protected MatchClass() {
    }

    public MatchClass(String name, DayOfWeek dayOfWeek, LocalTime startsAt, String venue) {
        this.name = name;
        this.dayOfWeek = dayOfWeek;
        this.startsAt = startsAt;
        this.venue = venue;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public DayOfWeek getDayOfWeek() { return dayOfWeek; }
    public LocalTime getStartsAt() { return startsAt; }
    public String getVenue() { return venue; }
}
