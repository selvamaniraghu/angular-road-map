Angular Interview Questions

	1. What is Angular?

		- Angular is a component-based front-end framework used to build dynamic, scalable, and single-page web applications.

	2. Difference between AngularJS and Angular

		- AngularJS is the first version of Angular built with JavaScript and follows MVC architecture, 
		whereas Angular is a complete rewrite using TypeScript with a component-based architecture, better performance, and modern features.

		| Feature              | AngularJS  | Angular             |
		| -------------------- | ---------- | ------------------- |
		| Language             | JavaScript | TypeScript          |
		| Architecture         | MVC        | Component-based     |
		| Performance          | Slower     | Faster              |
		| Mobile Support       | Limited    | Strong              |
		| Data Binding         | Two-way    | One-way (default)   |
		| Dependency Injection | Basic      | Advanced            |
		| DOM Handling         | Direct     | Virtual DOM-like    |
		| Support              | Deprecated | Actively maintained |

	3. What is TypeScript?

		- TypeScript is a strongly typed superset of JavaScript developed by Microsoft. It adds static typing and modern features to JavaScript and compiles into plain JavaScript.

	4. What is a decorator?

		- A decorator in Angular is a function that adds metadata to classes or their members. 
		It is used by Angular to identify and configure components, services, modules, and other elements.

			@Component → defines a component
			@NgModule → defines a module
			@Injectable → defines a service
			@Input → receive data
			@Output → send data

	5. What is Zone.js?

		- Zone.js is a library used by Angular to intercept asynchronous operations like events, HTTP calls, and timers, and automatically trigger change detection to update the UI.