for pathname in "$@"; do
    if [ ! -f "$pathname" ]; then #if this is not a regular file or the pathname does not exist
        echo "$pathname: missing" #prints the word missing
        echo #prints blank line
        continue #goes to next param in the for loop
    fi
 
    echo "$pathname:" # if the pathname exists and if it is a regular file
    grep -oE '[A-Za-z]{4,}' "$pathname" | tr '[:upper:]' '[:lower:]' | sort | uniq -c | sort -nr | head -5 #pipeline for top 5 words, >3 letters
 
    echo #print blank line
done #break
