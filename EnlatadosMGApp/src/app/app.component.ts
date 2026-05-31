import { Component } from '@angular/core';
import { IonApp, IonRouterOutlet } from '@ionic/angular/standalone';
import { createAnimation } from '@ionic/angular';

@Component({
  selector: 'app-root',
  templateUrl: 'app.component.html',
  standalone: true,
  imports: [IonApp, IonRouterOutlet],
})
export class AppComponent {

  customPageTransition = (_: HTMLElement, opts: any) => {
    const enteringEl = opts.enteringEl;
    const leavingEl = opts.leavingEl;

    const enteringAnimation = createAnimation()
      .addElement(enteringEl)
      .duration(320)
      .easing('ease-out')
      .fromTo('opacity', '0', '1')
      .fromTo('transform', 'translateX(24px)', 'translateX(0)');

    const leavingAnimation = createAnimation()
      .addElement(leavingEl)
      .duration(260)
      .easing('ease-in')
      .fromTo('opacity', '1', '0')
      .fromTo('transform', 'translateX(0)', 'translateX(-18px)');

    return createAnimation()
      .addAnimation([enteringAnimation, leavingAnimation]);
  };

}