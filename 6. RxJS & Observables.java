RxJS & Observables

	=> What is RxJS?

		- RxJS (Reactive Extensions for JavaScript) is a library used in Angular to handle asynchronous data streams using Observables.

	=> What is an Observable?

		- An Observable is a stream of data that can emit multiple values over time (like API responses, user input, events).

	=> Example

		this.http.get('/api/users')
		  .subscribe(res => {
		    console.log(res);
		  });

		  - .subscribe() is required to receive data.

	=> Common RxJS Operators

		- map() → transform data
		- filter() → filter values
		- switchMap() → cancel previous request
		- mergeMap() → run multiple requests
		- debounceTime() → delay input (search)

	=> Example with Operator

		this.search.valueChanges.pipe(
		  debounceTime(300),
		  switchMap(val => this.api.search(val))
		).subscribe();

	=> What is Subject?

		- Acts as both Observable and Observer

	=> BehaviorSubject

		- Stores latest value and emits it to new subscribers

			Example: const subject = new BehaviorSubject('initial');

	=> Quick Flow

		👉 Observable → emits data
		👉 Operator → modifies data
		👉 Subscribe → receives data

	=> Why use switchMap?

		- It cancels previous API calls and uses the latest one.

	=> Why unsubscribe?

		- To prevent memory leaks.

	=> What is lazy execution?

		- Observable runs only when subscribed.

=> RxJS Operators

	1. map

		- map transforms each emitted value into a new value.

		Example:

			this.http.get('/api/users').pipe(
			  map((res: any) => res.data)
			).subscribe(data => console.log(data));

			- Converts response format

		- map is used to transform data emitted by an observable.

	2. switchMap (VERY IMPORTANT)

		- switchMap cancels the previous observable and switches to a new one.

		Example:

			this.search.valueChanges.pipe(
			  debounceTime(300),
			  switchMap(value => this.api.search(value))
			).subscribe();

			- Used in search APIs

		- switchMap cancels previous requests and processes only the latest one.

	3. mergeMap

		- mergeMap allows multiple inner observables to run simultaneously.

		Example:

			from([1,2,3]).pipe(
			  mergeMap(id => this.api.getUser(id))
			).subscribe();

			- Runs all API calls in parallel

		- mergeMap executes multiple observables in parallel without canceling them.

	4. debounceTime

		- debounceTime delays emission of values until a specified time has passed.

		Example:

			this.search.valueChanges.pipe(
			  debounceTime(300)
			).subscribe();

			- Prevents frequent API calls while typing

		- debounceTime delays execution to avoid rapid repeated events.

	=> Quick Comparison (VERY IMPORTANT)

		| Operator     | Behavior                     |
		| ------------ | ---------------------------- |
		| map          | Transform data               |
		| switchMap    | Cancel previous, take latest |
		| mergeMap     | Run all in parallel          |
		| debounceTime | Delay events                 |