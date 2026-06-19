package com.futsalclub.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "match_participants")
public class MatchParticipant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "match_id", nullable = false)
    private Match match;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(nullable = false, length = 1)
    private String teamCode;

    @Column(nullable = false)
    private int goals;

    @Column(nullable = false)
    private boolean goalkeeper;

    protected MatchParticipant() {
    }

    public MatchParticipant(Match match, Member member, String teamCode, boolean goalkeeper) {
        this.match = match;
        this.member = member;
        this.teamCode = teamCode;
        this.goalkeeper = goalkeeper;
    }

    public Long getId() { return id; }
    public Match getMatch() { return match; }
    public Member getMember() { return member; }
    public String getTeamCode() { return teamCode; }
    public int getGoals() { return goals; }
    public boolean isGoalkeeper() { return goalkeeper; }
}
