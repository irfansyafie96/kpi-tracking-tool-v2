# Product Context

## Why This Project Exists

Internal tool for evaluating staff performance. Replaces subjective feedback with customizable KPI framework. Admin configures roles/KRAs/metrics to match company needs.

## Problems Solved

- Inconsistent evaluation criteria across PMs
- No visibility into staff performance for PD
- Manual score calculations prone to error
- No audit trail for evaluation evidence
- Inflexible role/metric structure

## How It Should Work

1. Admin logs in → Master Setup → configures roles, KRAs, metrics, weights
2. Admin creates user accounts (username/password)
3. PD creates project → assigns BA/QA to project
4. PM selects project → adds members → submits evaluations for each
5. BA/QA login → view their own scores
6. PD login → view dashboards filtered by project/employee

## User Experience Goals

- **Clarity** - PM sees rubric text next to each score option (1-4) inline
- **Enforcement** - Submit blocked until all metrics complete
- **Transparency** - Dashboard shows exactly what PM submitted per metric
- **Speed** - Form grouped by KRA for faster navigation
- **Flexibility** - Admin can customize entire framework via Master Setup

## Key Workflows

```
Admin: Login → Master Setup (roles/kras/metrics) → Create User Accounts
PD: Login → Create Projects → View Dashboard
PM: Login → Select Project → Add Members → Submit Evaluations
BA/QA: Login → View Own Scores
```

## Constraints

- Single company internal use only
- No offline mode required
- Must work in Chrome/Edge latest
