Data Binding

	- Data binding is a mechanism that connects the component (TypeScript) with the template (HTML), allowing data to flow between them.

	- Data binding in Angular is a way to synchronize data between the component and the view. 
	It supports one-way binding like interpolation and property binding, event binding from view to component, and two-way binding using ngModel.

	=> Types of Data Binding (4 Types)

		1. Interpolation (Component → View)

			- Displays component data in the template. {{ name }}

		2. Property Binding (Component → View)

			- Binds component data to element properties. <img [src]="imageUrl">

		3. Event Binding (View → Component)

			- Sends user actions to the component. <button (click)="save()"></button>

		4. Two-Way Binding (Both Ways)

			- Syncs data between component and UI. <input [(ngModel)]="username">



