Feature: Advanced Delivery Cost Calculator
  As a logistics manager
  I want to verify distance calculations, pricing tiers, and total delivery costs
  So that our billing system is completely accurate

  Background:
    Given the following price list:
      | MaxDistance | Price |
      | 5           | 50    |
      | 10          | 100   |
      | 9999        | 20    |

  # ТЕСТ 1: Перевіряємо тільки математику (координати -> кілометри)
  Scenario Outline: Verify map distance calculation logic
    Given pickup point is X: <x1>, Y: <y1>
    And drop-off point is X: <x2>, Y: <y2>
    When I calculate the map distance
    Then the rounded distance should be <expected_dist> km

    Examples:
      | x1 | y1 | x2 | y2 | expected_dist |
      | 0  | 0  | 3  | 4  | 5             |
      | 1  | 1  | 1  | 5  | 4             |
      | 0  | 0  | 5  | 12 | 13            |
      | -3 | -4 | 0  | 0  | 5             |

  # ТЕСТ 2: Перевіряємо тільки фінансову частину (кілометри -> гроші)
  Scenario Outline: Verify pricing rules for specific distances
    Given a delivery distance of <distance> km
    When I calculate cost for this distance
    Then the cost should be <expected_cost>

    Examples:
      | distance | expected_cost |
      | 3        | 50            |
      | 5        | 50            |
      | 6        | 100           |
      | 10       | 100           |
      | 15       | 300           |

  # ТЕСТ 3: End-to-End (від координат одразу до фінальної ціни)
  Scenario Outline: Verify End-to-End delivery calculation
    Given pickup point is X: <x1>, Y: <y1>
    And drop-off point is X: <x2>, Y: <y2>
    When I calculate cost
    Then the cost should be <expected_cost>

    Examples:
      | x1 | y1 | x2 | y2 | expected_cost |
      | 0  | 0  | 3  | 4  | 50            |
      | 0  | 0  | 5  | 12 | 260           |