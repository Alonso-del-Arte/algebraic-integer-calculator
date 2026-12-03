# The Basics of Algebraic Number Theory

In this document, I will try to explain the mathematical concepts involved in 
this project as simply as I can. I'm not aiming for mathematical rigor.

## The concept of algebraic integers

When we just refer to **integers**, we're referring to the numbers that are 
obtained by the repeated addition or subtraction of 1. Adding 1 repeatedly gives 
the **counting numbers** $1, 2, 3, \ldots$, sometimes notated $\mathbb Z^+$ (the 
notation $\mathbb N$ is also used sometimes). 

Subtracting 1 from itself once gives 0, and subtracting 1 again and again 
gives us the additive inverses of the counting numbers, $-1, -2, -3, \ldots$, 
sometimes notated $\mathbb Z^-$.

Joining $\mathbb Z^-$ and $\mathbb Z^+$ with 0 gives us $\mathbb Z$. Each $n \in 
\mathbb Z$ is a solution to $x$ to the rather unremarkable equation $x - n = 0$, 
in which of course $x = n$.

This infinite collection of integers that is $\mathbb Z$ forms a ring that is 
"closed under" addition and "closed under" multiplication. This means that if 
$a$ and $b$ are in $\mathbb Z$, then their sum $a + b$ and their product $ab$ 
are also in $\mathbb Z$. This might seem trivial and obvious, but it is very 
helpful as we try to generalize the concept of integers to other domains.

Something much more interesting happens when, given some integer $n \gt 1$, we 
construct an equation $$x^n + \sum_{i = 0}^{n - 1} a_i x^i = 0,$$ where the 
$a_i$ are regular integers, but almost certainly the solution $x$ is not a 
regular integer or even a rational number.

Such a number $x$ is then called an **algebraic integer**, and its algebraic 
degree is $n$, provided it isn't also a solution to an equation with a smaller 
$n$ for the exponent of the leading $x$.

For example, one solution of $x^3 - 3x^2 + 3x - 19 = 0$ is $$1 + \frac{{\root 3 
\of {12}}^2}{2}.$$ Thanks to the fundamental theorem of algebra, we know that 
that equation has three solutions.

An algebraic integer belongs to infinitely many rings, at least one of degree 
$n$ and infinitely many of degrees that are nontrivial positive multiples of 
$n$. For example, the numbers of $\mathbb Z$ are also included in all other 
rings of algebraic integers.

## Arithmetic on positive, negative numbers

Obviously a positive number times a positive number is also a positive number. 
And a positive number times a negative number is a negative number. From this it 
follows that a negative number times a negative number is a positive number, but 
this is a conceptual hurdle to lots of people and requires a bit of explanation.

Multiplication is repeated addition. For example, 5 &times; 7 = 35, which we can 
verify as 0 + 5 + 5 + 5 + 5 + 5 + 5 + 5 and 0 + 7 + 7 + 7 + 7 + 7. 

Likewise, both &minus;5 &times; 7 and &minus;7 &times; 5 equal &minus;35. We can 
verify that as, for example, 0 &minus; 5 &minus; 5 &minus; 5 &minus; 5 &minus; 5 
&minus; 5 &minus; 5. But if both multiplicands are negative, this goes in the 
other direction, to positive numbers.

I felt it necessary to go over these basic facts because they are consequential 
for many rings of algebraic integers.

## Real, imaginary and complex numbers

All numbers are real in the sense that they exist and we can perform 
arithmetical operations on them. The terms "real," "imaginary" and "complex" 
arise from misunderstandings from long ago and are now too entrenched to change.

By this long-standing terminology, a **real number** is either a number from 
$\mathbb Z$ or a number that is somewhere on a straight line between two 
consecutive numbers from $\mathbb Z$. Every integer $d$ from $\mathbb Z^+$ 
figures in an equation of the form $x^n - d = 0$ where $n$ is a positive even 
integer. Each such equation has $n$ solutions. For example, $x = \root 8 \of 7$ 
is one solution to $x^8 - 7 = 0$.

But an equation $x^n + d = 0$ with $n$ a positive even integer seems to not have 
any solutions in real numbers. For example, $x^2 + 7 = 0$ has no solutions in 
real numbers. Shifting the 7 to the right of the equals sign, we obtain the 
equation $x^2 = -7$. Clearly $x = -\sqrt 7 \approx -2.645751311$ is not a 
solution, since then $x^2 = 7$, not $-7$.

Likewise, $x^4 + 7 = 0$ has no solutions in real numbers either. The number $x = 
-\root 4 \of 7 \approx -1.626576561697786$ is not a solution, since then $x^4 = 
7$, not $-7$.

In the 16<sup>th</sup> Century, mathematicians like Girolamo Cardano resolved 
these kinds of quandaries by imagining that there exists a number $i$ such that 
$i^2 = -1$. Then, to solve an equation of the form $x^2 = d$ where $d$ is 
negative, it became a simple matter of multiplying $\sqrt{-d}$ by $i$. 

So, to solve $x^2 = -7$, we take $\sqrt 7$ and multiply it by $i$. We can notate 
this example as either $i \sqrt 7$, which might be regarded as more correct, or 
as $\sqrt{-7}$, which might not be regarded as correct but which I find more 
straightforward. However you notate this, we're talking about a purely imaginary 
number: it has 0 for a real part and not 0 for an imaginary part.

The example $x^4 + 7 = 0$ is a little more complicated. So we're going to set 
that one aside for now and instead look at the similar $x^4 + 1 = 0$. Rewriting, 
we obtain $x^4 = -1$. This suggests that $x^2 = i$ and therefore $x = \sqrt i$.

But then what is $\sqrt i$? As it turns out, it's $$\frac{1}{\sqrt 2} + 
\frac{i}{\sqrt 2},$$ which is a number with both a nonzero real part and a 
nonzero imaginary part. We don't need a different kind of number for such 
arithmetic with complex numbers. The complex numbers are complete for all 
arithmetic operations except those involving division by zero.

## Divisibility

Just as with $\mathbb Z$, all the rings that will be discussed below are closed 
under addition and closed under multiplication. But they're not closed under 
division.

We can restate this thus: given a ring $R$, if $a \in R$ and $b \in R$, then 
$a + b \in R$ and $ab \in R$, but $\frac{a}{b}$ and $\frac{b}{a}$ might be 
outside $R$.

For example, 7 and 22 are numbers in $\mathbb Z$, and we see that $7 + 22 = 29$ 
and 7 &times; 22 = 164 are also in $\mathbb Z$. Clearly 164 is divisible by both 
7 and 22.

But neither $\frac{7}{22}$ nor $\frac{22}{7}$ are in $\mathbb Z$. Then we say 22 
is not divisible by 7 and 7 is not divisible by 22.

### Zero and units

Every ring we will be discussing in this document has the number 0. No number is 
divisible by zero, but zero is divisible by all numbers other than itself. Zero 
is the additive identity. Given any number $x$, we see that $x + 0 = x$.

And then there are the units, which are numbers that every number in the ring is 
divisible by. In $\mathbb Z$, the units are &minus;1 and 1, which correspond to 
the equations $x + 1 = 0$ and $x - 1 = 0$. In many rings, &minus;1 and 1 are the 
only units. Some rings have those two units and a few more units, and some rings 
have infinitely many more units besides those two.

The number 1 is the multiplicative identity. Given any number $x$, we see that 
$x \times 1 = x$.

A number multiplied by a unit is an **associate** of that number. For example, 
47 multiplied by &minus;1 is &minus;47, and so &minus;47 is an associate of 47, 
and vice-versa. A number is trivially its own associate.

Multiplying a nonzero number by a unit other than 1 gives a different number, 
but the equations are similar. In the previous example, 47 is the solution to 
$x - 47 = 0$, and &minus;47 is the solution to $x + 47 = 0$.

### Irreducible numbers and prime numbers

Most numbers in a ring are divisible by a few other numbers in that ring and not 
divisible by any other numbers in that ring.

If a number that is not a unit is divisible only by units and associates, then 
it is said to be **irreducible**. For example, &minus;47 is irreducible, as it's 
divisible only by itself, &minus;1, 1 and 47.

The definition of irreducible might sound familiar, and you might think that 
it's the same as the definition of prime numbers. And indeed in $\mathbb Z$, all 
irreducible numbers are also prime numbers. But there are many domains in which 
not all irreducible numbers are prime, and the set of all prime numbers in the 
domain form a proper subset of all irreducible numbers.

A non-unit number $p$ in some ring $R$ is said to be **prime** if whenever $p$ 
divides $ab$ for any combination of $a, b \in R$, then $p$ divides either $a$ or 
$b$.

For example, &minus;47 divides 2256 = 47 &times; 48. But 48 is clearly not 
prime, since, for example, if we express 2256 as 16 &times; 141, we find that 48 
clearly does not divide 16 and it's also clear that 48 does not divide 141 
either, which is an odd number. And 48 is not irreducible either, since it's 
divisible by 2 and by 3.

In $\mathbb Z$, every nonzero, non-unit number is either irreducible and prime 
or reducible and not prime. There are no irreducible but non-prime numbers in 
$\mathbb Z$. Disregarding multiplication by units, every nonzero number in 
$\mathbb Z$ has one unique factorization into primes. A ring with these 
properties is then called a **unique factorization domain** (UFD).

In my opinion, non-UFDs are far more interesting. And for each degree higher 
than 1, there are infinitely many rings that are not UFDs.

### The Euclidean algorithm for GCD

Euclid was an ancient Greek mathematician who wrote down many important facts of 
basic mathematics. Among those is what might be the simplest algorithm for 
determining the greatest common divisor of two integers in $\mathbb Z^+$. That 
algorithm is easily adapted for all of $\mathbb Z$, and with a little more 
effort for other rings

(FINISH WRITING)

(FINISH WRITING)

### Ideals

In a sense, ideals ideals impose unique factorization on domains that are not 
UFDs. A ring has infinitely many ideals. Each ideal has only one distinct 
factorization into ideals, even in rings where numbers have multiple distinct 
factorizations.

An ideal is generated by one or two numbers in the ring. One number generates a 
principal ideal. Two numbers may generate what I call, for lack of a better 
term, a secondary ideal.

Given a ring $R$ such as $\mathbb Z$ and a number $a \in R$, the **principal 
ideal** $\langle a \rangle$ is simply the set of all numbers of the form $ax$, 
where $x \in R$ also. Then $a$ is said **to generate** the ideal $\langle a 
\rangle$.

For example, in $\mathbb Z$, the principal ideal $\langle 3 \rangle$ simply 
consists of 0 and all negative and positive multiples of 3. The number 3 
generates the ideal $\langle 3 \rangle$.

An ideal generated by a number in a ring is exactly equal to an ideal generated 
by that same number multiplied by any unit in the ring. Algebraically, $\langle 
a \rangle = \langle ua \rangle$, where $a \in R$ and $u$ is any unit in $R$. For 
example, $\langle 3 \rangle = \langle -3 \rangle$.

Whatever the ring, the principal ideal $\langle 1 \rangle$ consists of the 
entire ring. This is also true if we replace 1 with any other unit, such as 
$-1$.

The ideal $\langle a, b \rangle$, consisting of all numbers of the form $ax + 
by$, where $a$, $b$, $x$ and $y$ are all in $R$, is a **secondary ideal** *if* 
the ideal can't be generated by any one single number in $R$.

For example, in $\mathbb Z$, the ideal $\langle 7, 3 \rangle$ looks like a 
secondary ideal, but it's in fact a principal ideal equal to the whole ring. It 
consists of all numbers of the form $7x + 3y$ with $\{x, y\} \in \mathbb Z$. 
But, as it turns out, that's all of $\mathbb Z$, since very number in $\mathbb 
Z$ can be expressed as $7x + 3y$.

Likewise, $\langle 16, 24 \rangle$ consists of all numbers of the form 
$16x + 24y$ with $\{x, y\} \in \mathbb Z$, but that boils down to the principal 
ideal $\langle 8 \rangle$.

We can perform arithmetic on ideals, such as multiplication. Which means that 
ideals can be factorized into prime ideals. A **prime ideal** is an ideal that 
can't contain any more numbers without being the whole ring. Also called a 
**maximal ideal**. In other words, an ideal is prime or maximal if the only 
ideal that it is properly contained in is the whole ring.

For example, in $\mathbb Z$, $\langle 19 \rangle$ is a prime or maximal ideal 
since the only way for it to contain more numbers is by being all of $\mathbb 
Z$. But $\langle 38 \rangle$ is properly contained in $\langle 19 \rangle$, thus 
$\langle 38 \rangle$ is not a prime ideal. Indeed $\langle 38 \rangle = \langle 
2 \rangle \langle 19 \rangle$.

No matter how we express an ideal in $\mathbb Z$, it always turns out to be a 
principal ideal. In fact, $\langle a, b \rangle = \langle \textrm{gcd}(a, b) 
\rangle$. $\mathbb Z$ is in fact a principal ideal domain. In a **principal 
ideal domain**, all ideals are principal ideals.

In the kinds of rings I'm looking at in this project, a principal ideal domain 
is also a unique factorization domain. Secondary ideals are much more useful in 
rings which are not unique factorization domains. That's because ideals always 
have unique factorization, even if the numbers they consist of don't have unique 
factorization.

## Rings of higher degree

### Degree 2

**Quadratic integers** are algebraic integers of degree 2, they're solutions to 
equations of the form $x^2 - Tx + N = 0$. The numbers $T$ and $N$ are plain but 
important integers that will be explained later on. Quadratic integers are much 
easier to understand and reckon than algebraic integers of degree 3 or higher.

Given a squarefree integer $d$, a number that is not divisible by any of the 
perfect squares 4, 9, 16, 25, 36, 49, etc., the number $\sqrt d$ is an algebraic 
integer that is a solution to the equation $x^2 - d = 0$, and it belongs to a 
ring of algebraic integers that includes lots of numbers besides the numbers of 
$\mathbb Z$. For example, $\sqrt{14}$ is one solution to $x^2 - 14 = 0$ (the 
other is $-\sqrt{14}$).

By adding $\sqrt d$ to itself and to the integers of $\mathbb Z$, we obtain all 
or some of the numbers of a ring sometimes notated as $\mathbb Z[\sqrt d]$. 
These are numbers of the form $a + b \sqrt d$, where $a$ and $b$ come from 
$\mathbb Z$.

An algebraic integer of degree $n$ has $n - 1$ conjugates. This means that each 
quadratic integer has precisely one conjugate.

The **trace** of an algebraic integer is the sum of all the roots of the 
characteristic polynomial, the **characteristic polynomial** being the equation, 
without the "= 0" part, of lowest degree for which the algebraic integer is a 
solution. In the case of quadratic integers of the form $a + b \sqrt d$, the 
trace $T = 2a$, since $(a - b \sqrt d) + (a + b \sqrt d) = 2a$.

The **norm** of an algebraic integer is the product of itself times its 
conjugates, which are just two numbers in the case of a quadratic integer. The 
norm is useful for comparing numbers that might not all be on the same straight 
line. The norm of a quadratic integer $a + b \sqrt d$ is $a^2 - db^2$.

Both the trace and the norm figure in the characteristic polynomial of an 
algebraic number of degree 2. If the trace and the norm are integers of degree 
1, then the algebraic number is an algebraic integer.

So, for example, $3 + \sqrt{-7}$ is an algebraic integer, having trace 6 and 
norm 16. The pertinent polynomial is $x^2 - 6x + 16$. As it turns out, the 
number $$\frac{3}{2} + \frac{\sqrt{-7}}{2}$$ is also an algebraic integer. The 
trace is 3 and the norm is 4, so the polynomial for this one is $x^2 - 3x + 4$.

Numbers such as that are sometimes misleadingly called "half-integers," but they 
are just as much algebraic integers as their doubles, as they have norms that 
are a quarter of the norm of their doubles.

Given integers $a$, $b$ and $d$, with the latter squarefree, the number 
$$\frac{a}{2} + \frac{b \sqrt d}{2}$$, with $a$ and $b$ both odd, is an 
algebraic integer only when $d \equiv 1 \pmod 4$ (such as for example &minus;7).

We may notate the norm of a number $x$ as $N(x)$. The norm is a multiplicative 
function. This means that $N(ab) = N(a) N(b)$. For example, if we multiply 
$$\frac{5}{2} + \frac{\sqrt{-7}}{2}$$ (which has norm 8) by 12 (which has norm 
144), we get $30 + 6 \sqrt{-7}$, which has norm $1152 = 8 \times 144$.

It follows as an obvious corollary that if $a$ is divisible by $b$, then $N(a)$ 
is divisible by $N(b)$. But we must not assume that $N(a) \mid N(b)$ necessarily 
means $a \mid b$. For example, $$\frac{5}{2} - \frac{\sqrt{-7}}{2}$$ has norm 8 
just like its conjugate, but it's not a divisor of $30 + 6 \sqrt{-7}$ like its 
conjugate. Still, this corollary turns out to be very useful in rings of higher 
degree.

These facts should have proofs in any elementary algebraic number theory book.

Some numbers that are prime in $\mathbb Z$ are not prime in a given quadratic 
ring. Obviously $d$ is never prime in the ring of integers of $\mathbb 
Q(\sqrt d)$, even if it is prime in $\mathbb Z$, since it can be factored as 
$(\sqrt d)^2$. Note that $\sqrt d$ has norm $-d$. For example, 7 is not prime in 
$\mathbb Z[\sqrt 7]$ since obviously $7 = (\sqrt 7)^2$. When a prime number $p$ 
is a divisor of $d$ in the ring of integers of $\mathbb Q(\sqrt d)$, $p$ is said 
to **ramify**.

It is usually more interesting when a number $p$ that is prime in $\mathbb Z$ is 
not prime in the ring of integers of $\mathbb Q(\sqrt d)$ on account of being 
divisible by $a - b \sqrt d$ and $a + b \sqrt d$, where $a$ and $b$ are both 
nonzero integers. In such a case, $p$ is said to **split**. For example, 3 is 
prime in $\mathbb Z$ but not in $\mathbb Z[\sqrt 7]$, since in the latter it can 
be factorized as $(-1)(2 - \sqrt 7)(2 + \sqrt 7)$.

If a number $p$ is prime in $\mathbb Z$ is also prime in the ring of integers of 
$\mathbb Q(\sqrt d)$, then it is said to be **inert**. In other words, it 
neither splits nor ramifies.

#### The Legendre symbol

To determine if a number $p$ that is prime in $\mathbb Z$ is also prime or not 
in a given ring of integers of $\mathbb Q(\sqrt d)$, we can readily derive the 
equations $a^2 - db^2 = \pm p$ and $a^2 - db^2 = \pm 4p$ from the norm function 
(the latter equation is relevant only when $d \equiv 1 \pmod 4$). For a 
factorization we need to find nonzero integer solutions to those equations.

But before we even try to solve those equations, it would be good to know if 
solutions even exist to be found. If there are integer solutions to the 
congruence $x^2 \equiv a \pmod p$, that suggests that $p$ splits in the ring of 
integers of $\mathbb Q(\sqrt a)$, we would like a somewhat simple function that 
gives us an answer, even if it's not a complete answer.

That function is the Legendre symbol, and its formula is 
$$\left(\frac{a}{p}\right) = a^{\frac{p - 1}{2}} \mod p,$$ where $p$ is an odd 
positive prime. This formula gives 1 if $p$ splits, 0 if $p$ ramifies and $-1$ 
if $p$ is inert.

To state this more precisely, the ideal $\langle p \rangle$ in the ring of 
integers of $\mathbb Q(\sqrt a)$ splits, ramifies or is inert according to the 
Legendre symbol $$\left(\frac{a}{p}\right)$$ being 1, 0 or $-1$. This is a 
distinction that is not all that important in a principal ideal domain.

There are at least a couple of properties of the Legendre symbol that make it 
easier to calculate the function without the aid of a computer: the law of 
quadratic reciprocity and the fact that the function is multiplicative.

The **law of quadratic reciprocity** is really a theorem that states that 
$$\left(\frac{p}{q}\right) = \left(\frac{q}{p}\right)$$ if $p$ and $q$ are both 
primes and either one or both of them are congruent to 1 modulo 4. But if both 
are congruent to 3 modulo 4, then 
$$\left(\frac{p}{q}\right) = -\left(\frac{q}{p}\right).$$ And of course 
$$\left(\frac{p}{p}\right) = 0.$$ Some of this assumes that both $p$ and $q$ are 
positive.

This simplifies computation because we can "flip" the symbol to make $p$ smaller
when that is convenient for us. For example, to calculate 
$$\left(\frac{3}{19687}\right)$$, we *could* painstakingly reckon $3^{9843} 
\pmod{19687}$. Or we could instead calculate $19687 \pmod 3$ and multiply by 
$-1$ (since both 3 and 19687 are congruent to 3 modulo 4).

The Legendre symbol is a multiplicative function, meaning that 
$$\left(\frac{ab}{p}\right) = 
\left(\frac{a}{p}\right)\left(\frac{b}{p}\right)$$ when $a$ and $b$ are coprime 
to each other.

(FINISH WRITING) EXAMPLE OF EASIER CALCULATION BY MULTIPLICATIVE

(FINISH WRITING)

#### Examples of multiple distinct factorizations of numbers

The most famous example of multiple distinct factorizations has got to be that 
of 6 in $\mathbb Z[\sqrt{-5}]$. It can be factorized as $2 \times 3$, just like 
in $\mathbb Z$. But in $\mathbb Z[\sqrt{-5}]$, the number 6 can also be 
factorized as $(1 - \sqrt{-5})(1 + \sqrt{-5})$.

Those are two distinct factorizations into irreducibles. Neither 2 nor 3 is 
divisible by either of $1 \pm \sqrt{-5}$, nor the other way around. For example, 
$$\frac{1 + \sqrt{-5}}{2}$$ has minimal polynomial $2x^2 - 2x + 3$, so it's not 
an algebraic integer. Likewise, we see that $$\frac{2}{1 + \sqrt{-5}}$$ has 
minimal polynomial $3x^2 - 2x + 2$, so that's not an algebraic integer either. 
The reader may verify the other divisions don't produce algebraic integers 
either.

The norms of these numbers make it obvious these numbers are not divisible by 
each other. The integers 2 and 3 have norms 4 and 9, respectively, while the 
numbers $1 \pm \sqrt{-5}$ both have norm 6. In order for any of these numbers to 
be reducible, there would have to exist in this domain at least one number with 
norm $\pm 2$ or $\pm 3$. Negative norms are not possible in imaginary quadratic 
rings, and we can readily verify the smallest possible norms in this domain are 
0, 1, 4, 5, 6, 9, 14, 16, etc. Therefore 2, 3, $1 \pm \sqrt{-5}$ are all 
irreducible but not prime.

These domains still have prime numbers. Often we find the prime numbers have 
prime norms. For example, the numbers $6 \pm \sqrt{-5}$ both have norm 41. 
Whatever number in this domain has a norm divisible by 41, we can verify that it 
is divisible by either $6 - \sqrt{-5}$ or its conjugate.

But there are also prime numbers with norms that are squares of primes. For 
example, 13 is prime in $\mathbb Z[\sqrt{-5}]$, and its norm is of course $169 = 
13^2$.

(FINISH WRITING)

(FINISH WRITING)

(FINISH WRITING)

#### Factorization into ideals

I reiterate that factorization into ideals is unique even when factorization 
into numbers is not. But in rings like $\mathbb Z[\sqrt{-5}]$, many prime ideals 
are secondary ideals, meaning that they are each generated by two distinct 
coprime numbers.

For example, in $\mathbb Z$, the ideals $\langle 2 \rangle$ and $\langle 2 
\rangle$ are prime ideals, but in $\mathbb Z[\sqrt{-5}]$, those two ideals are 
products of secondary ideals. We see that $\langle 2 \rangle = \langle 2, 1 + 
\sqrt{-5} \rangle^2$ and $\langle 3 \rangle = \langle 3, 1 - \sqrt{-5} \rangle 
\langle 3, 1 + \sqrt{-5} \rangle$.

The factorization of $\langle 2 \rangle$ requires a little more explanation than 
is normally given. The prime ideal $\langle 2, 1 + \sqrt{-5} \rangle$ consists 
of all numbers in this ring of the form $2x + (1 + \sqrt{-5})y$. If we set $x = 
-\sqrt{-5}$ and $y = 1$, then we have $-2 \sqrt{-5} + 1 + \sqrt{-5} = 1 - 
\sqrt{-5}$. Therefore $\langle 2, 1 - \sqrt{-5} \rangle = \langle 2, 1 + 
\sqrt{-5} \rangle$.

And so the factorization of $\langle 2 \rangle$ in $\mathbb Z[\sqrt{-5}]$ is 
$\langle 2, 1 + \sqrt{-5} \rangle^2$. More generally, the factorization of 
$\langle 2 \rangle$ in the ring of integers of $\mathbb Q(\sqrt d)$ is

* $$\left\langle 2, \frac{1}{2} \pm \frac{\sqrt d}{2} \right\rangle$$ if $d 
\equiv 1 \pmod 8$
* $\langle 2, \sqrt d \rangle^2$ if $d \equiv 2 \pmod 4$
* $\langle 2, 1 + \sqrt d \rangle^2$ if $d \equiv 3 \pmod 4$
* prime if $d \equiv 5 \pmod 8$

Of course if the ring of integers of $\mathbb Q(\sqrt d)$ is a unique 
factorization domain, any ideal that looks like a secondary ideal works out to a 
principal ideal. For example, the table above gives the factorization of 
$\langle 2 \rangle$ in $\mathbb Z[\sqrt{14}]$ as $\langle 2, \sqrt{14} 
\rangle^2$. But the greatest common divisor of 2 and $\sqrt{14}$ is $4 + 
\sqrt{14}$, so the factorization of $\langle 2 \rangle$ in $\mathbb 
Z[\sqrt{14}]$ is actually $\langle 4 + \sqrt{14} \rangle^2$.

Given an odd prime $p$ in $\mathbb Z$, the factorization of $\langle p \rangle$ 
in the ring of integers of $\mathbb Q(\sqrt d)$ depends on whether $p$ is a 
divisor of $d$, and if not, does the congruence $x^2 \equiv d \pmod p$ have 
solutions in integers or not. These three scenarios correspond to the Legendre 
symbol $\left(\frac{d}{p}\right)$ being 0, 1 or $-1$. Then $\langle p \rangle$

* is prime if the Legendre symbol is $-1$
* factorizes as $\langle p, \sqrt d \rangle^2$ if the Legendre symbol is 0
* factorizes as $\langle p, x \pm \sqrt d \rangle$ if the Legendre symbol is 1

Of course if $d = \pm p$ then the factorization of $\langle p \rangle$ is then 
$\langle \sqrt d \rangle^2$. For the factorization of the numbers we might have 
to adjust with multiplication by $-1$.

For the next three examples, consider $\mathbb Z[\sqrt{10}]$. Since 
$\left(\frac{10}{7}\right) = -1$, the number 7 is prime in this domain as is the 
ideal $\langle 7 \rangle$. The number 5 can't be prime in this domain, but it 
turns out to be irreducible, and there are multiple distinct factorizations of 
multiples of 5. At least the ideal $\langle 5 \rangle$ has a unique 
factorization as $\langle 5, \sqrt{10} \rangle^2$. The number 3 is not a divisor 
of 10, but it also turns out to be irreducible but not prime in this domain. 
From the factorization of $\langle 3 \rangle = \langle 3, 1 \pm sqrt{10} 
\rangle$ we can readily derive multiple distinct factorizations of multiples of 
3, such as that $9 = 3^2 = (-1)(1 \pm sqrt{10})$.

(FINISH WRITING)

(FINISH WRITING)

(FINISH WRITING)

(FINISH WRITING)

(FINISH WRITING)

### Degree 3

There are considerably many more kinds of cubic rings than there are quadratic 
rings.

First we'll deal with pure cubic rings. A **pure cubic ring** arises from 
joining $\root 3 \of d$ to $\mathbb Z$, where $d$ is cubefree but not 
necessarily squarefree. Pure cubic rings are purely real regardless of the sign 
of $d$. Still, there's plenty of complexity to these rings.

Given $a, b, c \in \mathbb Z$, we can rely on $a + b \root 3 \of d + c (\root 3 
\of d)^2$ to be an algebraic integer. The norm function for an algebraic number 
in a pure cubic ring is $a^3 + b^3 d + c^3 d^2 - 3abcd$. Clearly $a, b, c \in 
\mathbb Z$ will give us an integer norm. Thus, for example, $3 + 2 \root 3 
\of{19} + (\root 3 \of{19})^2$ has norm 198, with minimal polynomial $x^3 - 
9x^2 - 87x - 198$.

But we might suspect that rational numbers with a denominator of 3 or 9 might 
also be algebraic integers in a pure cubic ring. And indeed we see for example 
that $$\frac{1}{3} + \frac{\root 3 \of{19}}{3} + \frac{(\root 3 \of{19})^2}{3}$$ 
is an algebraic integer with norm 12 and minimal polynomial $x^3 - x^2 - 6x - 
12$.

I haven't yet figured out the requirements on such fractions. (FINISH WRITING)

Denominators $2$ and $6$ are also possible, these may occur when $d$ is cubefree 
but not squarefree. For example, $\frac{1}{3} - \frac{4 \root 3 \of{116}}{3} + 
\frac{5 (\root 3 \of{116})^2}{6}$ is an algebraic integer, with minimal 
polynomial $x^3 - x^2 + 387x  - 7641$.

(FINISH WRITING)

The number $d$ may be negative, but the rings of $\mathbb Q(\root 3 \of d)$ and 
$\mathbb Q(\root 3 \of {-d})$ are exactly the same. Given $a + b \root 3 \of d + 
c (\root 3 \of d)^2$, that number can be expressed as number in $\mathbb Q(\root 
3 \of {-d})$ with the simple conversion $a - b \root 3 \of {-d} + c (\root 3 \of 
{-d})^2$. The signs of $a$ and $c$ remain the same.

(FINISH WRITING)

(FINISH WRITING)

(FINISH WRITING)

(FINISH WRITING)

### Degree 4

As with degree 3, we will first consider the "pure" rings. For degree 4, this 
means the rings obtained by adjoining $\mathbb Q$ to $\root 4 \of d$, where $d$ 
is not divisible by any perfect fourth powers other than $1$ but may be 
divisible by cubes or squares.

(FINISH WRITING)

(FINISH WRITING) intermediate quadratic rings

(FINISH WRITING)

(FINISH WRITING)

Next, we will consider biquadratic rings. Given $a$ and $b$ both squarefree 
integers, and distinct, the number $\sqrt a + \sqrt b$ is an algebraic integer 
of degree 4. For example, the polynomial for 
$\sqrt 2 + \sqrt 3$ is $x^4 + 10x^2 + 1$.

(FINISH WRITING)
