package ru.edu.pr03;
public class ApprovalRouter {
    public static final long FINANCE_LIMIT = 500_000L;
    public ApprovalRoute route(long amount, boolean urgent, RiskLevel risk, boolean containsPersonalData) {
        if(risk == RiskLevel.HIGH){
            return ApprovalRoute.DIRECTOR_REVIEW;
        }
        if(containsPersonalData){
            return ApprovalRoute.SECURITY_REVIEW;
        }
        if(amount >= 500_000){
            return ApprovalRoute.FINANCE_REVIEW;
        }
        if(amount < 500_000 && urgent){
            return ApprovalRoute.FAST_TRACK;
        }
        return ApprovalRoute.STANDARD;
    }
}
