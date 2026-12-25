# Coding Problems

All exercises are intentionally unsolved. Completion status starts at `NOT STARTED`. Java 8 stream problems use the deterministic data returned by `InsuranceDataProvider`; the dataset reference date is 2025-01-01.

## Java 8 insurance problems

| Problem ID | Problem statement | Difficulty | Relevant Java class | Expected input | Expected output format / rules | Completion status |
|---|---|---|---|---|---|---|
| J8-01 | Find all active insurance policies | BEGINNER | FilterDemo | 40 policies | List of ACTIVE policies; empty input produces an empty list. | NOT STARTED |
| J8-02 | Find all expired policies | BEGINNER | FilterDemo | 40 policies | List of EXPIRED policies (not LAPSED); empty input produces an empty list. | NOT STARTED |
| J8-03 | Find all customers from Pune | BEGINNER | FilterDemo | 20 customers | List of customers whose city is Pune; empty input produces an empty list. | NOT STARTED |
| J8-04 | Find customers above age 30 | BEGINNER | FilterDemo | 20 customers | List with age > 30; the boundary age 30 is excluded. | NOT STARTED |
| J8-05 | Extract all customer names | BEGINNER | MapDemo | 20 customers | List of names preserving source encounter order. | NOT STARTED |
| J8-06 | Convert customer names to uppercase | BEGINNER | MapDemo | 20 customers | Uppercase names preserving source encounter order. | NOT STARTED |
| J8-07 | Find distinct customer cities | BEGINNER | DistinctDemo | 20 customers | Unique city names in first-seen order. | NOT STARTED |
| J8-08 | Sort customers by age | BEGINNER | SortedDemo | 20 customers | Ascending age; break ties by customerId for deterministic output. | NOT STARTED |
| J8-09 | Sort policies by premium amount | BEGINNER | SortedDemo | 40 policies | Ascending premium; break ties by policyId. | NOT STARTED |
| J8-10 | Count active policies | BEGINNER | StreamBasicsDemo | 40 policies | Non-negative count; zero for empty input. | NOT STARTED |
| J8-11 | Find highest premium policy | INTERMEDIATE | MinMaxDemo | 40 policies | All policies tied at maximum premium; empty input yields no result. | NOT STARTED |
| J8-12 | Find second-highest distinct premium | INTERMEDIATE | MinMaxDemo | 40 policies | Second distinct premium in descending order; no result if fewer than two distinct values. | NOT STARTED |
| J8-13 | Find third-highest distinct premium | INTERMEDIATE | MinMaxDemo | 40 policies | Third distinct premium in descending order; no result if fewer than three distinct values. | NOT STARTED |
| J8-14 | Calculate total premium amount | INTERMEDIATE | ReduceDemo | 40 policies | BigDecimal sum; zero for empty input; do not use floating-point arithmetic. | NOT STARTED |
| J8-15 | Average premium by policy type | INTERMEDIATE | GroupingByDemo | 40 policies | Map of policy type to average BigDecimal, rounded to two decimal places using HALF_UP; omit empty groups. | NOT STARTED |
| J8-16 | Group customers by city | INTERMEDIATE | GroupingByDemo | 20 customers | Map of city to customers; empty input yields an empty map. | NOT STARTED |
| J8-17 | Group policies by policy type | INTERMEDIATE | GroupingByDemo | 40 policies | Map of policy type to policies; no empty groups. | NOT STARTED |
| J8-18 | Group claims by claim status | INTERMEDIATE | GroupingByDemo | 25 claims | Map of claim status to claims; no empty groups. | NOT STARTED |
| J8-19 | Partition policies active vs non-active | INTERMEDIATE | PartitioningByDemo | 40 policies | Map with true=ACTIVE and false=all other statuses; both keys have lists, possibly empty. | NOT STARTED |
| J8-20 | Convert customers into a map | INTERMEDIATE | ToMapDemo | 20 customers | Map keyed by customerId; duplicate IDs are invalid input and must be reported. | NOT STARTED |
| J8-21 | Find duplicate premium amounts | INTERMEDIATE | AdvancedStreamProblems | 40 policies | Distinct premium values appearing at least twice, with occurrence counts; empty result if none. | NOT STARTED |
| J8-22 | Find customers with multiple policies | INTERMEDIATE | AdvancedStreamProblems | 20 customers and 40 policies | Customer records with policy count > 1, plus count; order by customerId. | NOT STARTED |
| J8-23 | Find customers without policies | INTERMEDIATE | AdvancedStreamProblems | 20 customers and 40 policies | Customers with no matching policy; includes both current no-policy customers. | NOT STARTED |
| J8-24 | Find policies without claims | INTERMEDIATE | AdvancedStreamProblems | 40 policies and 25 claims | Policies with no matching claim; compare by policyId. | NOT STARTED |
| J8-25 | Highest premium policy in each category | INTERMEDIATE | AdvancedStreamProblems | 40 policies | Map of policy type to every policy tied at that type maximum; omit absent types. | NOT STARTED |
| J8-26 | Top three distinct premiums by policy type | ADVANCED | AdvancedStreamProblems | 40 policies | Map of type to descending distinct premium values; include fewer than three when unavailable. | NOT STARTED |
| J8-27 | Successful payment amount by customer city | ADVANCED | AdvancedStreamProblems | 20 customers, 40 policies, 30 payments | Map of city to BigDecimal successful payment total; join payment->policy->customer by IDs and count each payment once; zero/empty map for no successes. | NOT STARTED |
| J8-28 | Customers with total policy premium above 100000 | ADVANCED | AdvancedStreamProblems | 20 customers and 40 policies | Customer and total BigDecimal premium where total > 100000; ties are retained and empty input yields none. | NOT STARTED |
| J8-29 | Claim approval percentage | ADVANCED | AdvancedStreamProblems | 25 claims | 100 * (APPROVED + SETTLED) / decided claims; exclude SUBMITTED and UNDER_REVIEW; return 0 when no claims are decided. | NOT STARTED |
| J8-30 | Policy types with highest claim frequency | ADVANCED | AdvancedStreamProblems | 25 claims and 40 policies | All policy types tied for highest claim count, joined through policyId; empty claims yields no result. | NOT STARTED |
| J8-31 | Customers with both health and motor insurance | ADVANCED | AdvancedStreamProblems | 20 customers and 40 policies | Customer records having at least one HEALTH and one MOTOR policy; return each customer once. | NOT STARTED |
| J8-32 | Most frequently purchased policy type | ADVANCED | AdvancedStreamProblems | 40 policies | All types tied at maximum policy count; empty policies yields no result. | NOT STARTED |
| J8-33 | Second-highest distinct premium per category | ADVANCED | AdvancedStreamProblems | 40 policies | Map of type to second distinct premium descending; omit types with fewer than two distinct values. | NOT STARTED |
| J8-34 | Group policies by city then type | ADVANCED | AdvancedStreamProblems | 20 customers and 40 policies | Nested map city->policy type->policies, joined by customerId; each policy appears once. | NOT STARTED |
| J8-35 | Duplicate customers by business key | ADVANCED | AdvancedStreamProblems | 20 customers | Group by normalized customerName + city; return groups with multiple IDs (including the deliberate duplicate record). | NOT STARTED |
| J8-36 | Customers with failed payments | ADVANCED | AdvancedStreamProblems | 20 customers, 40 policies, 30 payments | Distinct customers with at least one FAILED payment, joined payment->policy->customer; return each once. | NOT STARTED |
| J8-37 | Policies expiring in next 30 days | ADVANCED | AdvancedStreamProblems | 40 policies and REFERENCE_DATE=2025-01-01 | ACTIVE policies with endDate > reference date and <= reference date + 30 days; empty result if none. | NOT STARTED |
| J8-38 | Customer with highest total coverage | ADVANCED | AdvancedStreamProblems | 20 customers and 40 policies | All customers tied for maximum sum of policy coverage; aggregate by customerId; no result when no policies exist. | NOT STARTED |
| J8-39 | Approved claim amount by customer | ADVANCED | AdvancedStreamProblems | 20 customers, 40 policies, 25 claims | Map of customerId to sum of approvedAmount for APPROVED and SETTLED claims; join via policy; zero/empty map if none. | NOT STARTED |
| J8-40 | Join customers, policies, claims, payments without double-counting | ADVANCED | AdvancedStreamProblems | All five datasets | One aggregate per customerId with distinct policy/claim counts and separately summed claim/payment amounts; never cross-multiply independent one-to-many rows. | NOT STARTED |

## Number, string, array, collection, and interview problems

| Problem ID | Problem statement | Difficulty | Relevant Java class | Expected input | Expected output format / rules | Completion status |
|---|---|---|---|---|---|---|
| N01 | Prime number | BEGINNER | numbers/PrimeNumberProblem.java | Integer n | Boolean; values below 2 are not prime. | NOT STARTED |
| N02 | Fibonacci series | BEGINNER | numbers/FibonacciSeriesProblem.java | Non-negative count n | Sequence of n integers; zero count gives empty sequence. | NOT STARTED |
| N03 | Factorial | BEGINNER | numbers/FactorialProblem.java | Non-negative integer n | Integer result or documented overflow behavior. | NOT STARTED |
| N04 | Armstrong number | BEGINNER | numbers/ArmstrongNumberProblem.java | Integer n | Boolean; document negative input behavior. | NOT STARTED |
| N05 | Palindrome number | BEGINNER | numbers/PalindromeNumberProblem.java | Integer n | Boolean. | NOT STARTED |
| N06 | Reverse number | BEGINNER | numbers/ReverseNumberProblem.java | Integer n | Integer result with overflow behavior documented. | NOT STARTED |
| N07 | Count repeated digits | INTERMEDIATE | numbers/CountRepeatedDigitsProblem.java | Integer n | Digit-to-frequency mapping for digits occurring more than once. | NOT STARTED |
| N08 | Find missing number | INTERMEDIATE | numbers/MissingNumberProblem.java | Distinct integer array and expected range | Missing integer; invalid ranges are reported. | NOT STARTED |
| S01 | Reverse a string | BEGINNER | strings/ReverseStringProblem.java | String | Reversed string; null and empty behavior stated. | NOT STARTED |
| S02 | Reverse individual words | BEGINNER | strings/ReverseWordsProblem.java | Sentence | Each word reversed, word order retained; whitespace policy stated. | NOT STARTED |
| S03 | Check palindrome | BEGINNER | strings/StringPalindromeProblem.java | String | Boolean under a documented case/punctuation policy. | NOT STARTED |
| S04 | Check anagram | INTERMEDIATE | strings/AnagramProblem.java | Two strings | Boolean under a documented normalization policy. | NOT STARTED |
| S05 | Character frequency | BEGINNER | strings/CharacterFrequencyProblem.java | String | Character-to-count mapping. | NOT STARTED |
| S06 | First non-repeating character | INTERMEDIATE | strings/FirstNonRepeatingCharacterProblem.java | String | First unique character or documented absence result. | NOT STARTED |
| S07 | Duplicate characters | INTERMEDIATE | strings/DuplicateCharactersProblem.java | String | Distinct repeated characters and counts. | NOT STARTED |
| S08 | Remove duplicate characters | INTERMEDIATE | strings/RemoveDuplicateCharactersProblem.java | String | Deduplicated string preserving first occurrence order. | NOT STARTED |
| S09 | Count words | BEGINNER | strings/CountWordsProblem.java | Sentence | Non-negative word count under documented delimiters. | NOT STARTED |
| S10 | Longest substring without repeating characters | ADVANCED | strings/LongestSubstringWithoutRepeatingCharactersProblem.java | String | Longest substring and length; ties use earliest occurrence. | NOT STARTED |
| A01 | Second largest distinct element | BEGINNER | arrays/SecondLargestDistinctElementProblem.java | Integer array | Second distinct maximum or documented insufficient-data result. | NOT STARTED |
| A02 | Find missing elements | INTERMEDIATE | arrays/MissingElementsProblem.java | Integer array and inclusive bounds | Sorted list of absent values. | NOT STARTED |
| A03 | Remove duplicates | BEGINNER | arrays/RemoveArrayDuplicatesProblem.java | Integer array | Unique values in first-seen order. | NOT STARTED |
| A04 | Move zeros to the end | BEGINNER | arrays/MoveZerosToEndProblem.java | Integer array | Non-zero order retained; zeros follow. | NOT STARTED |
| A05 | Two Sum | INTERMEDIATE | arrays/TwoSumProblem.java | Integer array and target | Index pair or documented no-match result; define duplicate-value handling. | NOT STARTED |
| A06 | Merge sorted arrays | INTERMEDIATE | arrays/MergeSortedArraysProblem.java | Two ascending integer arrays | One ascending merged array. | NOT STARTED |
| A07 | Array rotation | INTERMEDIATE | arrays/ArrayRotationProblem.java | Array and rotation count | Rotated array; define direction and empty-input behavior. | NOT STARTED |
| A08 | Find common elements | INTERMEDIATE | arrays/CommonElementsProblem.java | Two integer arrays | Common values under a stated duplicate policy. | NOT STARTED |
| A09 | Maximum subarray sum | ADVANCED | arrays/MaximumSubarraySumProblem.java | Integer array | Maximum contiguous sum and optional bounds; define empty input. | NOT STARTED |
| C01 | Sort HashMap by values | INTERMEDIATE | collections/SortHashMapByValuesProblem.java | Map of policy IDs to amounts | Ordered entries; equal values tie-break by key. | NOT STARTED |
| C02 | Find duplicate elements | BEGINNER | collections/FindDuplicateElementsProblem.java | List of values | Distinct duplicate values and optionally counts. | NOT STARTED |
| C03 | Convert List to Map | INTERMEDIATE | collections/ConvertListToMapProblem.java | Customer list | Map keyed by customerId; duplicate keys are reported. | NOT STARTED |
| C04 | Custom sorting using Comparator | INTERMEDIATE | collections/ComparatorSortingProblem.java | Policy list | Ordered by chosen fields with explicit tie-breakers. | NOT STARTED |
| C05 | Mutable HashMap key problems | ADVANCED | collections/MutableHashMapKeyProblem.java | Map and mutable key | Observed lookup behavior explained without relying on unspecified iteration order. | NOT STARTED |
| C06 | HashMap vs ConcurrentHashMap behavior | ADVANCED | collections/HashMapConcurrentHashMapProblem.java | Two maps and coordinated concurrent tasks | Documented guarantees and results; no timing-dependent assertions. | NOT STARTED |
| X01 | Java 8 Stream API problems | ADVANCED | streams/Java8StreamProblems.java | Reusable insurance datasets | See J8-01 through J8-40 for exact requirements. | NOT STARTED |
| I01 | Senior developer interview exercises | ADVANCED | interview/SeniorInterviewProblems.java | Insurance workflow scenario and constraints | Structured response: assumptions, design, failure cases, and trade-offs. | NOT STARTED |
