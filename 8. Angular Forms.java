Angular Forms

	- Angular Forms are used to handle user input, validation, and form submission in an application.

	- There are two types: template-driven forms, which are simple and defined in HTML, and reactive forms, which are more powerful and defined in TypeScript using FormGroup and FormControl.

	=> Types of Angular Forms

		1. Template-Driven Forms

			- Forms are created using HTML template with directives like ngModel.

			Example: <input [(ngModel)]="name" name="name">

			=> Key Points:
				
				- Simple and easy
				- Logic in HTML
				- Suitable for small forms

		2. Reactive Forms (Most Important)

			- Forms are defined in TypeScript using FormGroup and FormControl.

			Example:

				form = new FormGroup({
				  name: new FormControl('')
				});

				<input [formControl]="form.get('name')">

			Key Points:
				
				- More control
				- Scalable
				- Better for complex forms

	=> Validation Example

		name = new FormControl('', Validators.required);