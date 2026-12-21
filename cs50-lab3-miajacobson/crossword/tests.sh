#!/bin/bash

javac -Xlint:all -d out -cp "$JUNIT" *.java
java -jar "$JUNIT" execute -cp out --scan-class-path

#MAIN TESTS

# base name of temporary files
tmp=/tmp/crosswordTest$$
# assume tests pass, unless they fail
outcome="Passed"

# no solution with given words
# expect: exit status nonzero, message on stdout, nothing on stderr
printf 'ABC XYZ\n' > $tmp.words1
printf 'No solution fits in a 5x5 grid.\n' > $tmp.expected1.out
printf '' > $tmp.expected1.err

java -cp out Crossword $tmp.words1 5 5 > $tmp.out 2> $tmp.err
status=$?

# check exit status
if (( $status == 0 )); then
    echo "Failed test 1 - wrong exit status $status"
    outcome="Failed"
fi

# check stdout
if ! cmp --quiet $tmp.expected1.out $tmp.out; then
    echo "Failed test 1 - wrong stdout"
    outcome="Failed"
fi

# check stderr
if ! cmp --quiet $tmp.expected1.err $tmp.err; then
    echo "Failed test 1 - wrong stderr"
    outcome="Failed"
fi

# empty word file
# expect: exit status 0, nothing on stdout, nothing on stderr
printf '' > $tmp.words2
printf '' > $tmp.expected2.out
printf '' > $tmp.expected2.err

java -cp out Crossword $tmp.words2 5 5 > $tmp.out 2> $tmp.err
status=$?

# check exit status
if (( $status != 0 )); then
    echo "Failed test 2 - wrong exit status $status"
    outcome="Failed"
fi

# check stdout
if ! cmp --quiet $tmp.expected2.out $tmp.out; then
    echo "Failed test 2 - wrong stdout"
    outcome="Failed"
fi

# check stderr
if ! cmp --quiet $tmp.expected2.err $tmp.err; then
    echo "Failed test 2 - wrong stderr"
    outcome="Failed"
fi

# wrong number of arguments
# expect: exit status nonzero, nothing on stdout

printf 'JAVA\nARRAY\nCLASS\n' > $tmp.words3
printf '' > $tmp.expected3.out

java -cp out Crossword $tmp.words3 9 > $tmp.out 2> $tmp.err
status=$?

# check exit status
if (( $status == 0 )); then
    echo "Failed test 3 - wrong exit status $status"
    outcome="Failed"
fi

# check stdout
if ! cmp --quiet $tmp.expected3.out $tmp.out; then
    echo "Failed test 3 - wrong stdout"
    outcome="Failed"
fi

# check stderr
if [ ! -s $tmp.err ]; then
    echo "Failed test 3 - expected an error message on stderr"
    outcome="Failed"
fi

# missing word file
# expect: exit status nonzero, nothing on stdout, a message on stderr
printf '' > $tmp.expected4.out

java -cp out Crossword $tmp.nosuchfile 5 5 > $tmp.out 2> $tmp.err
status=$?

# check exit status
if (( $status == 0 )); then
    echo "Failed test 4 - wrong exit status $status"
    outcome="Failed"
fi

# check stdout
if ! cmp --quiet $tmp.expected4.out $tmp.out; then
    echo "Failed test 4 - wrong stdout"
    outcome="Failed"
fi

# check stderr
if [ ! -s $tmp.err ]; then
    echo "Failed test 4 - expected an error message on stderr"
    outcome="Failed"
fi

echo "$outcome"

# cleanup
rm -f $tmp.*
