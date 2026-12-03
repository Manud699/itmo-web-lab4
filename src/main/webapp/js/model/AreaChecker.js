/**
 * Same rules as ru.itmo.web.lab4.model.AreaChecker.
 * Used only to colour the points on the graph for the current R;
 * the stored result is always decided by the server.
 */
export class AreaChecker {
  isHit(x, y, r) {
    return this.#isInQuarterCircle(x, y, r) || this.#isInRectangle(x, y, r) || this.#isInTriangle(x, y, r);
  }

  #isInQuarterCircle(x, y, r) {
    return x <= 0 && y >= 0 && x * x + y * y <= r * r;
  }

  #isInRectangle(x, y, r) {
    return x >= 0 && y >= 0 && x <= r / 2 && y <= r;
  }

  #isInTriangle(x, y, r) {
    return x >= 0 && y <= 0 && y >= x - r / 2;
  }
}
