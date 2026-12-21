if [ $# -eq 0 ]; then # checks to see if more than 0 arguments passed
    exit 0 #end code
fi #ends if statement
 
echo "Files" #prints heading 'Files'
echo #blank line
for pathname in "$@"; do #loops thru each argument
    if [ -d "$pathname" ]; then #tests if arg is a dir
        echo "- $pathname (directory; skipped)" #as instructed on spec
    elif [ ! -e "$pathname" ]; then #tests if arg exists
        echo "- $pathname (missing; skipped)" #as instructed on spec
    else
        echo "- $pathname" #arg is reg file
    fi #ends if statement
done

echo 
for pathname in "$@"; do #
    if [ -f "$pathname" ]; then # checking if it is a real file, not a dir, etc.
        case "$pathname" in
            *.c)    lang="c" ;; #if find something ending in '.c', stop checking further patterns
            *.java) lang="java" ;; #"
            *.sh)   lang="bash" ;; #"
            *)      lang="" ;;
        esac #closes 'case' statement
 
        echo "## $pathname" #level 2 markdown stating name of file
        echo
        echo '```'"$lang" #makes heading of ```bash, ```C, etc.
        cat "$pathname" #prints contents of file
        echo '```'
        echo
    fi
done 
