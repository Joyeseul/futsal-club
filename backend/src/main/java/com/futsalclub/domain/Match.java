package com.futsalclub.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "matches")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "match_class_id", nullable = false)
    private MatchClass matchClass;

    @Column(nullable = false)
    private LocalDateTime startsAt;

    @Column(nullable = false, length = 120)
    private String venue;

    @Column(nullable = false)
    private int teamAScore;

    @Column(nullable = false)
    private int teamBScore;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MatchStatus status;

    protected Match() {
    }

    public Match(MatchClass matchClass, LocalDateTime startsAt, String venue) {
        this.matchClass = matchClass;
        this.startsAt = startsAt;
        this.venue = venue;
        this.status = MatchStatus.SCHEDULED;
    }

    public Long getId() { return id; }
    public MatchClass getMatchClass() { return matchClass; }
    public LocalDateTime getStartsAt() { return startsAt; }
    public String getVenue() { return venue; }
    public int getTeamAScore() { return teamAScore; }
    public int getTeamBScore() { return teamBScore; }
    public MatchStatus getStatus() { return status; }
}
