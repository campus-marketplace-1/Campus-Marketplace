# Campus Marketplace — HDD Hypotheses

## Hypothesis 1: AI Product Description

We believe that AI-generated product descriptions
will improve users' understanding of listed products.

Experiment:
- Control group: AI description OFF
- Treatment group: AI description ON

Metric:
- Product comprehension quiz accuracy

Success criterion:
- At least a 10-percentage-point improvement
  in comprehension accuracy.

## Hypothesis 2: Personalized Recommendations

We believe that personalized product recommendations
will increase product click-through rates.

Experiment:
- Control group: Recommendations OFF
- Treatment group: Recommendations ON

Metric:
- Product recommendation click-through rate (CTR)

Success criterion:
- At least a 10% relative increase in CTR.

## Feature Toggle Configuration

Configuration file:
src/main/resources/flags.json

Features:
- aiProductDescription
- personalizedRecommendations

## Current Implementation

The current Java prototype demonstrates feature
visibility through console output.

JUnit tests verify configuration reading,
boolean toggle behavior, and application output.

Real AI generation, recommendation algorithms,
and user experiments are not yet implemented.

## Experiment Status

Status: Planned

No real user experiment data has been collected yet.
