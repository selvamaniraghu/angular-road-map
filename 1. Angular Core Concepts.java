Angular Core Concepts (Must Prepare)

	1. What is a component in Angular?

		- A component is the core building block of Angular applications. It consists of a TypeScript class for logic, an HTML template for the view, and CSS for styling. 
		Components control a part of the UI and are defined using the @Component decorator.

		=> Structure of a Component

			- Every Angular component has 3 main parts:

				1. TypeScript Class (Logic) - Handles data and behavior
				2. HTML Template (View) - Defines UI
				3. Styles (CSS) - Controls design

			- Component Decorator

				- Angular uses @Component decorator to define a component:

					-> selector → HTML tag name
					-> templateUrl → HTML file
					-> styleUrls → CSS file(s)

	2. Difference between Component vs Directive

		- A component is a special type of directive that has its own template and is used to build UI, 
		whereas directives are used to modify the behavior or structure of existing DOM elements. 
		Components are used as HTML elements, while directives are applied as attributes.

		Key Differences

			- Every component is internally a directive
			- Directives don’t have a view
			- Components are used for UI creation, directives for DOM manipulation

	3. Lifecycle hooks

		- Lifecycle hooks are methods provided by Angular that allow us to tap into different stages of a component’s life, 
		such as creation, initialization, change detection, view rendering, and destruction. 
		Common hooks include ngOnInit for initialization, ngOnChanges for input changes, ngAfterViewInit for accessing the DOM, and ngOnDestroy for cleanup.

		=> Why They Matter

			- Initialize data
			- Respond to input changes
			- Access DOM
			- Clean up resources (very important in real projects)

		=> Complete Lifecycle Flow (Order)

			1. constructor
			2. ngOnChanges
			3. ngOnInit
			4. ngDoCheck
			5. ngAfterContentInit
			6. ngAfterContentChecked
			7. ngAfterViewInit
			8. ngAfterViewChecked
			9. ngOnDestroy

		=> Important Hooks Explained

			1. constructor

				- Dependency Injection
				- Basic setup

				❌ Don’t put business logic here

			2. ngOnInit (Most Used)

				- API calls
				- Initial data loading

			3. ngOnChanges

				 Triggered when: @Input() values change

			4. ngDoCheck

				- Runs on every change detection cycle

				- Used for: Custom change detection

				- Rarely used (performance heavy)

			5. ngAfterViewInit

				- Accessing DOM elements

				- @ViewChild

			6. ngOnDestroy (Very Important)

				- Unsubscribing Observables

				- Clearing timers

		=> Visual Flow (Easy to Remember)

			Create → Init → Change → View → Destroy