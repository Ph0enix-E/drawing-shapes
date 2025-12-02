One time the code differed from what I wanted it to do is when I was making a while loop inside another while loop, 
the inside while loop would only run once, because the variable wouldn't get reset each time. I scanned my code, 
and realized that I needed to add a line resetting the variable to 0 inside the outside while loop but outside the 
inside while loop to make sure the inside while loop runs every time.

One compilation error I got was when I coding this assignment was when I was trying to get the turtle into my code. 
I tried to add it be writing Turtle turtle; but this doesnt't work when making Turtle objects, it is used for making 
the normal objects, like ints and Strings. I was able to fix this error after figuring out that I needed to initialize 
the variable by writing: Turtle turtle = new Turtle().